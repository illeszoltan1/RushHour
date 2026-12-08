package rushhour;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class EredmenyAdatbazisTest {
    @TempDir
    Path tempDir;

    @Test
    void savesWinsAndPrintsHighScores() {
        String url = "jdbc:sqlite:" + tempDir.resolve("scores.db");
        EredmenyAdatbazis database = new EredmenyAdatbazis(url);
        database.addWin("Anna");
        database.addWin("Bela");
        database.addWin("Anna");

        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output));
            database.printTop();
        } finally {
            System.setOut(original);
        }

        String result = output.toString();
        assertTrue(result.contains("Anna - 2 wins"));
        assertTrue(result.contains("Bela - 1 wins"));
        assertTrue(result.indexOf("Anna") < result.indexOf("Bela"));
    }

    @Test
    void databaseErrorsAreHandledWithoutCrashing() {
        String url = "jdbc:sqlite:" + tempDir.resolve("missing-folder").resolve("scores.db");
        EredmenyAdatbazis database = new EredmenyAdatbazis(url);
        assertDoesNotThrow(() -> database.addWin("Anna"));
        assertDoesNotThrow(database::printTop);
    }
}
