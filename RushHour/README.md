# Rush Hour – konzolos játék

Java 21-ben készült konzolos logikai játék, amelyben a játékos a gép ellen játszik.

## A játék célja

A játékos az **A** autót próbálja kijuttatni a jobb oldali kijáraton, a gép pedig a **B** autót a bal oldali kijáraton. Az autók csak a saját irányukban mozgathatók, és nem haladhatnak át egymáson.

## Indítás

A projekt IntelliJ IDEA-ból az `Inditas` osztály `main` metódusával indítható. Parancssorból:

## Irányítás

A játékos neve után a `begin` paranccsal indul a játék. Mozgatás például:

- `A right`
- `C up 2`
- `F down`

További parancsok: `restart`, `highscore`, `help`, `end`.

## Pálya és eredmények

A kezdőpálya a `map.txt` fájlból töltődik be. A győzelmeket a program SQLite-adatbázisban tárolja.
