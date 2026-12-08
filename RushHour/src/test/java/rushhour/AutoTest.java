package rushhour;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AutoTest {
    @Test void horizontalAutoMovesAndHasValueMethods() {
        Auto a = new Auto("a", 2, 1, 2, true);
        a.move(2);
        assertEquals(3, a.getCol());
        assertEquals("A", a.getId());
        assertEquals(a, new Auto("A", 2, 3, 2, true));
        assertEquals(a.hashCode(), new Auto("A", 2, 3, 2, true).hashCode());
        assertTrue(a.toString().contains("A"));
    }
    @Test void verticalAutoMoves() {
        Auto a = new Auto("C", 1, 4, 2, false);
        a.move(-1);
        assertEquals(0, a.getRow());
    }
    @Test void invalidAutoIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Auto("", 0, 0, 2, true));
        assertThrows(IllegalArgumentException.class, () -> new Auto("A", 0, 0, 1, true));
    }
}
