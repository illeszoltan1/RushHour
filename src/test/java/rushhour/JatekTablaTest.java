package rushhour;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JatekTablaTest {
    @Test
    void constructorRejectsInvalidBoardSize() {
        assertThrows(IllegalArgumentException.class, () -> new JatekTabla(0, 6));
        assertThrows(IllegalArgumentException.class, () -> new JatekTabla(6, 0));
    }

    @Test
    void addsAndFindsVehiclesWithoutCaseSensitivity() {
        JatekTabla board = new JatekTabla(6, 12);
        Auto car = new Auto("A", 2, 1, 2, true);
        board.addAuto(car);
        assertSame(car, board.findAuto("a"));
        assertNull(board.findAuto("B"));
        assertEquals(6, board.getRows());
        assertEquals(12, board.getCols());
        assertEquals(1, board.getAutos().size());
    }

    @Test
    void rejectsNullAndDuplicateVehicles() {
        JatekTabla board = new JatekTabla(6, 12);
        assertThrows(IllegalArgumentException.class, () -> board.addAuto(null));
        board.addAuto(new Auto("A", 2, 1, 2, true));
        assertThrows(IllegalArgumentException.class,
                () -> board.addAuto(new Auto("a", 3, 1, 2, true)));
    }

    @Test
    void vehicleListCannotBeChangedFromOutside() {
        JatekTabla board = new JatekTabla(6, 12);
        board.addAuto(new Auto("A", 2, 1, 2, true));
        assertThrows(UnsupportedOperationException.class, () -> board.getAutos().clear());
    }
}
