package rushhour;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class LepesEllenorzoTest {
    @Test void movesAutoInBothDirections() {
        JatekTabla b = new JatekTabla(6, 12);
        b.addAuto(new Auto("C", 1, 2, 2, true));
        LepesEllenorzo s = new LepesEllenorzo(b);
        assertTrue(s.move(b.findAuto("C"), 2));
        assertEquals(4, b.findAuto("C").getCol());
        assertTrue(s.move(b.findAuto("C"), -1));
        assertEquals(3, b.findAuto("C").getCol());
    }
    @Test void blockedAndInvalidMovesAreRejected() {
        JatekTabla b = new JatekTabla(6, 12);
        b.addAuto(new Auto("C", 1, 2, 2, true));
        b.addAuto(new Auto("D", 1, 4, 2, true));
        LepesEllenorzo s = new LepesEllenorzo(b);
        assertFalse(s.move(b.findAuto("C"), 1));
        assertFalse(s.move(b.findAuto("C"), 0));
        assertFalse(s.move(null, 1));
        assertFalse(s.isEmpty(-1, 0, null));
        assertFalse(s.isEmpty(1, 2, b.findAuto("D")));
        assertFalse(s.isWin("X"));
    }
    @Test void verticalAutoCanMoveUpAndDown() {
        JatekTabla board = new JatekTabla(6, 12);
        board.addAuto(new Auto("C", 2, 5, 2, false));
        LepesEllenorzo service = new LepesEllenorzo(board);
        assertTrue(service.move(board.findAuto("C"), -1));
        assertEquals(1, board.findAuto("C").getRow());
        assertTrue(service.move(board.findAuto("C"), 2));
        assertEquals(3, board.findAuto("C").getRow());
    }

    @Test void emptyJatekTablaHasNoComputerMove() {
        LepesEllenorzo service = new LepesEllenorzo(new JatekTabla(6, 12));
        assertNull(service.randomMove());
        assertFalse(service.isWin("A"));
    }

    @Test void targetCarsCanLeaveOnlyThroughTheirExit() {
        JatekTabla aJatekTabla = new JatekTabla(6, 12);
        aJatekTabla.addAuto(new Auto("A", 2, 10, 2, true));
        LepesEllenorzo aService = new LepesEllenorzo(aJatekTabla);
        assertTrue(aService.move(aJatekTabla.findAuto("A"), 2));
        assertTrue(aService.isWin("A"));
        JatekTabla bJatekTabla = new JatekTabla(6, 12);
        bJatekTabla.addAuto(new Auto("B", 3, 0, 2, true));
        LepesEllenorzo bService = new LepesEllenorzo(bJatekTabla);
        assertTrue(bService.move(bJatekTabla.findAuto("B"), -2));
        assertTrue(bService.isWin("B"));
    }
    @Test void randomMoveComesFromPossibleMoves() {
        JatekTabla b = new JatekTabla(6, 12);
        b.addAuto(new Auto("C", 1, 1, 2, true));
        LepesEllenorzo s = new LepesEllenorzo(b, new Random(1));
        assertNotNull(s.randomMove());
    }
    @Test void boardStoresAutosWithoutDuplicates() {
        JatekTabla b = new JatekTabla(6, 12);
        b.addAuto(new Auto("A", 2, 0, 2, true));
        assertNotNull(b.findAuto("a"));
        assertThrows(IllegalArgumentException.class, () -> b.addAuto(new Auto("A", 3, 0, 2, true)));
        assertThrows(UnsupportedOperationException.class, () -> b.getAutos().clear());
    }

    @Test void moveRollsBackWhenALaterCellIsBlocked() {
        JatekTabla board = new JatekTabla(6, 12);
        Auto moving = new Auto("C", 1, 1, 2, true);
        board.addAuto(moving);
        board.addAuto(new Auto("D", 1, 4, 2, true));
        LepesEllenorzo service = new LepesEllenorzo(board);
        assertFalse(service.move(moving, 3));
        assertEquals(1, moving.getCol());
    }

    @Test void verticalMoveCannotLeaveBoard() {
        JatekTabla board = new JatekTabla(6, 12);
        Auto car = new Auto("C", 0, 2, 2, false);
        board.addAuto(car);
        LepesEllenorzo service = new LepesEllenorzo(board);
        assertFalse(service.move(car, -1));
        assertEquals(0, car.getRow());
    }

    @Test void isEmptyDetectsOtherVehicleAndAllowsMovingVehicleCell() {
        JatekTabla board = new JatekTabla(6, 12);
        Auto a = new Auto("A", 2, 1, 2, true);
        board.addAuto(a);
        LepesEllenorzo service = new LepesEllenorzo(board);
        assertTrue(service.isEmpty(2, 1, a));
        assertFalse(service.isEmpty(2, 1, null));
        assertFalse(service.isEmpty(6, 0, a));
    }

    @Test void validMovesReturnsMovesAndGetterReturnsOriginalBoard() {
        JatekTabla board = new JatekTabla(6, 12);
        board.addAuto(new Auto("C", 0, 0, 2, true));
        LepesEllenorzo service = new LepesEllenorzo(board, new Random(2));
        assertSame(board, service.getJatekTabla());
        assertFalse(service.validMoves().isEmpty());
    }

    @Test void winRequiresCorrectTargetAndCorrectExitDirection() {
        JatekTabla board = new JatekTabla(6, 12);
        board.addAuto(new Auto("A", 2, 10, 2, true));
        board.addAuto(new Auto("B", 3, 0, 2, true));
        board.addAuto(new Auto("C", 1, 0, 2, false));
        LepesEllenorzo service = new LepesEllenorzo(board);
        assertFalse(service.isWin("C"));
        assertFalse(service.isWin("B"));
        assertFalse(service.isWin("A"));
        assertTrue(service.move(board.findAuto("A"), 1));
        assertTrue(service.isWin("A"));
        assertTrue(service.move(board.findAuto("B"), -2));
        assertTrue(service.isWin("B"));
    }
}
