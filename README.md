# Rush Hour – konzolos játék

Java 21-ben készült, parancssoros logikai játék, amelyben a játékos a számítógép ellen játszik egy 6×12-es táblán.

## A játék célja

A játékos az **A** autót próbálja kijuttatni a jobb oldali kijáraton, a gép pedig a **B** autót a bal oldali kijáraton. Az autók csak a saját irányukban mozoghatnak, és nem haladhatnak át egymáson.

## Indítás és irányítás

A program az IntelliJ IDEA-ban az `Inditas` osztály `main` metódusával indítható. A játékos neve után a `begin` paranccsal kezdhető a játék.

Mozgatási példák:
- `A right 2`
- `C up 2`
- `F down 3`

## Pálya és eredmények

A kezdőpálya a `map.txt` fájlból töltődik be. A játékosok győzelmeit a program SQLite-adatbázisban tárolja. A `highscore` paranccsal megtekinthetők a korábbi eredmények.
