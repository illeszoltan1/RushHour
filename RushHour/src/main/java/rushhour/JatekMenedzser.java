package rushhour;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class JatekMenedzser {
    private static final Logger log = LoggerFactory.getLogger(JatekMenedzser.class);
    private final Scanner scanner;
    private final PalyaFajlKezelo palyaKezelo;
    private final EredmenyAdatbazis eredmenyek;
    private final PalyaKirajzolo kirajzolo;

    public JatekMenedzser() {
        this(new Scanner(System.in), new PalyaFajlKezelo(),
                new EredmenyAdatbazis(), new PalyaKirajzolo());
    }

    public JatekMenedzser(Scanner scanner, PalyaFajlKezelo palyaKezelo,
                          EredmenyAdatbazis eredmenyek, PalyaKirajzolo kirajzolo) {
        this.scanner = scanner;
        this.palyaKezelo = palyaKezelo;
        this.eredmenyek = eredmenyek;
        this.kirajzolo = kirajzolo;
    }

    public void start() {
        System.out.print("Jatekos neve: ");
        String nev = scanner.nextLine().trim();
        if (nev.isBlank()) {
            nev = "Jatekos";
        }

        JatekTabla palya = palyaKezelo.load("map.txt");
        LepesEllenorzo ellenorzo = new LepesEllenorzo(palya);
        boolean elindult = false;

        System.out.println("Te vagy az A auto jatekosa, a gep a B autot iranyitja.");
        System.out.println("Barmelyik autot mozgathatod.");
        parancsokKiirasa();

        while (true) {
            kirajzolo.print(palya);
            if (elindult) {
                System.out.println(nev + " kovetkezik.");
            } else {
                System.out.println("A jatek inditasahoz ird be: begin");
            }
            System.out.print("> ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String parancs = scanner.nextLine().trim();
            if (parancs.equalsIgnoreCase("end")) {
                break;
            }
            if (parancs.equalsIgnoreCase("help")) {
                parancsokKiirasa();
                continue;
            }
            if (parancs.equalsIgnoreCase("highscore")) {
                eredmenyek.printTop();
                continue;
            }
            if (parancs.equalsIgnoreCase("begin") || parancs.equalsIgnoreCase("restart")) {
                palya = palyaKezelo.load("map.txt");
                ellenorzo = new LepesEllenorzo(palya);
                elindult = true;
                System.out.println("Uj jatek indult.");
                continue;
            }
            if (!elindult) {
                System.out.println("Eloszor inditsd el a jatekot a begin paranccsal.");
                continue;
            }

            String[] adatok = parancs.split("\\s+");
            if (adatok.length < 2 || adatok.length > 3) {
                System.out.println("Pelda: A right vagy C up 2");
                continue;
            }

            int tav = 1;
            if (adatok.length == 3) {
                try {
                    tav = Integer.parseInt(adatok[2]);
                } catch (NumberFormatException exception) {
                    System.out.println("A tavolsag pozitiv egesz szam legyen.");
                    continue;
                }
            }

            Auto auto = palya.findAuto(adatok[0]);
            int lepes = iranybolLepes(auto, adatok[1], tav);
            if (lepes == 0 || !ellenorzo.move(auto, lepes)) {
                System.out.println("Ez a lepes nem szabalyos: akadaly vagy palyaszel.");
                continue;
            }

            if (ellenorizGyoztest(ellenorzo, nev)) {
                break;
            }

            String gepLepese = ellenorzo.randomMove();
            if (gepLepese == null) {
                System.out.println("A gepnek nincs ervenyes lepese.");
                break;
            }
            String[] gepAdatok = gepLepese.split(" ");
            int gepTav = Integer.parseInt(gepAdatok[1]);
            Auto gepAuto = palya.findAuto(gepAdatok[0]);
            String gepIrany = iranyNeve(gepAuto, gepTav);
            ellenorzo.move(gepAuto, gepTav);
            System.out.println("A gep lepese: " + gepAuto.getId() + " " + gepIrany
                    + " " + Math.abs(gepTav));

            if (ellenorizGyoztest(ellenorzo, nev)) {
                break;
            }
        }

        log.info("A jatek veget ert.");
        System.out.println("Koszonjuk a jatekot!");
    }

    private int iranybolLepes(Auto auto, String irany, int tav) {
        if (auto == null || tav <= 0) {
            return 0;
        }
        if (auto.isHorizontal()) {
            if (irany.equalsIgnoreCase("right")) {
                return tav;
            }
            if (irany.equalsIgnoreCase("left")) {
                return -tav;
            }
        } else {
            if (irany.equalsIgnoreCase("down")) {
                return tav;
            }
            if (irany.equalsIgnoreCase("up")) {
                return -tav;
            }
        }
        return 0;
    }

    private String iranyNeve(Auto auto, int lepes) {
        if (auto.isHorizontal()) {
            if (lepes > 0) {
                return "right";
            }
            return "left";
        }
        if (lepes > 0) {
            return "down";
        }
        return "up";
    }

    private boolean ellenorizGyoztest(LepesEllenorzo ellenorzo, String nev) {
        if (ellenorzo.isWin("A")) {
            System.out.println("Gratulalok, " + nev + " nyert!");
            eredmenyek.addWin(nev);
            return true;
        }
        if (ellenorzo.isWin("B")) {
            System.out.println("A gep nyert.");
            eredmenyek.addWin("Gep");
            return true;
        }
        return false;
    }

    private void parancsokKiirasa() {
        System.out.println("Parancsok:");
        System.out.println("  begin       - jatek inditasa");
        System.out.println("  A right     - az A auto egy mezovel jobbra");
        System.out.println("  C up 2      - a C auto ket mezovel felfele");
        System.out.println("  restart     - palya ujrakezdese");
        System.out.println("  highscore   - eredmenyek megjelenitese");
        System.out.println("  help        - parancsok listaja");
        System.out.println("  end         - kilepes");
        System.out.println("Iranyok: up, down, left, right");
    }
}
