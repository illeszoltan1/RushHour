package rushhour;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PalyaFajlKezeloTest {
    @TempDir
    Path tempDir;

    @Test
    void loadsDefaultJatekTablaWithBothTargets() {
        JatekTabla board = new PalyaFajlKezelo().defaultJatekTabla();
        assertEquals(6, board.getRows());
        assertEquals(12, board.getCols());
        assertNotNull(board.findAuto("A"));
        assertNotNull(board.findAuto("B"));
    }

    @Test
    void missingFileUsesDefaultJatekTabla() {
        assertEquals(7, new PalyaFajlKezelo().load("not-existing-map.txt").getAutos().size());
    }

    @Test
    void readsJatekTablaFromTextFile() throws Exception {
        Path file = tempDir.resolve("map.txt");
        Files.writeString(file, "6 12\nA 2 1 2 true\nB 3 9 2 true\n");
        JatekTabla board = new PalyaFajlKezelo().load(file.toString());
        assertEquals(2, board.getAutos().size());
        assertEquals(1, board.findAuto("A").getCol());
    }

    @Test
    void invalidFileFallsBackToDefaultJatekTabla() throws Exception {
        Path file = tempDir.resolve("bad-map.txt");
        Files.writeString(file, "wrong data");
        assertEquals(7, new PalyaFajlKezelo().load(file.toString()).getAutos().size());
    }

    @Test
    void fileWithoutBothTargetVehiclesUsesDefaultBoard() throws Exception {
        Path file = tempDir.resolve("missing-targets.txt");
        Files.writeString(file, "6 12\nC 1 1 2 true\n");
        JatekTabla board = new PalyaFajlKezelo().load(file.toString());
        assertEquals(7, board.getAutos().size());
        assertNotNull(board.findAuto("A"));
        assertNotNull(board.findAuto("B"));
    }

    @Test
    void duplicateVehicleInFileUsesDefaultBoard() throws Exception {
        Path file = tempDir.resolve("duplicate.txt");
        Files.writeString(file, "6 12\nA 2 1 2 true\nA 3 1 2 true\nB 3 9 2 true\n");
        assertEquals(7, new PalyaFajlKezelo().load(file.toString()).getAutos().size());
    }

    @Test
    void loadsMapFromClasspathResource() {
        JatekTabla board = new PalyaFajlKezelo().load("map.txt");
        assertNotNull(board.findAuto("A"));
        assertNotNull(board.findAuto("B"));
    }
}
