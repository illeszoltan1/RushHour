package rushhour;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class PalyaFajlKezelo {
    private static final Logger log = LoggerFactory.getLogger(PalyaFajlKezelo.class);

    public JatekTabla load(String file) {
        try {
            Path path = Path.of(file);
            if (Files.exists(path)) {
                try (Scanner scanner = new Scanner(path)) { return readJatekTabla(scanner); }
            }
            InputStream input = getClass().getResourceAsStream("/" + file);
            if (input == null) return defaultJatekTabla();
            try (Scanner scanner = new Scanner(input)) { return readJatekTabla(scanner); }
        } catch (Exception exception) {
            log.error("Could not load board. The default board will be used.", exception);
            return defaultJatekTabla();
        }
    }

    private JatekTabla readJatekTabla(Scanner scanner) {
        JatekTabla board = new JatekTabla(scanner.nextInt(), scanner.nextInt());
        while (scanner.hasNext()) {
            String id = scanner.next();
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            int length = scanner.nextInt();
            boolean horizontal = scanner.nextBoolean();
            board.addAuto(new Auto(id, row, col, length, horizontal));
        }
        if (board.findAuto("A") == null || board.findAuto("B") == null) {
            throw new IllegalArgumentException("The board must contain A and B");
        }
        return board;
    }

    public JatekTabla defaultJatekTabla() {
        JatekTabla board = new JatekTabla(6, 12);
        board.addAuto(new Auto("A", 2, 1, 2, true));
        board.addAuto(new Auto("B", 3, 9, 2, true));
        board.addAuto(new Auto("C", 0, 4, 2, false));
        board.addAuto(new Auto("D", 1, 7, 2, false));
        board.addAuto(new Auto("E", 2, 5, 2, false));
        board.addAuto(new Auto("F", 4, 2, 2, true));
        board.addAuto(new Auto("G", 5, 6, 2, true));
        return board;
    }
}
