package rushhour;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class JatekMenedzserTest {
    @Test
    void exitsWhenInputEndsBeforeGameStarts() {
        JatekMenedzser manager = manager("Tesztelo\n");
        assertDoesNotThrow(manager::start);
    }

    @Test
    void handlesHelpHighScoreAndEndCommands() {
        FakeDatabase database = new FakeDatabase();
        JatekMenedzser manager = manager("Tesztelo\nhelp\nhighscore\nend\n", database);
        assertDoesNotThrow(manager::start);
        assertEquals(1, database.highScoreCalls);
    }

    @Test
    void requiresGameToStartAndRejectsMalformedCommands() {
        JatekMenedzser manager = manager("\nA right\nbegin\nA\nA right nope\nX right\nA up\nend\n");
        assertDoesNotThrow(manager::start);
    }

    @Test
    void restartStartsANewBoardAndInvalidMovesDoNotCrash() {
        JatekMenedzser manager = manager("Jatekos\nbegin\nrestart\nA left 1\nend\n");
        assertDoesNotThrow(manager::start);
    }

    @Test
    void executesComputerMoveAfterAValidNonWinningPlayerMove() {
        JatekMenedzser manager = manager("Jatekos\nbegin\nC down 1\nend\n");
        assertDoesNotThrow(manager::start);
    }

    @Test
    void recordsComputerWinWhenBLeavesThroughItsExit() {
        FakeDatabase database = new FakeDatabase();
        JatekTabla board = new JatekTabla(6, 12);
        board.addAuto(new Auto("A", 2, 1, 2, true));
        board.addAuto(new Auto("B", 3, 9, 2, true));
        JatekMenedzser manager = new JatekMenedzser(
                new Scanner("Anna\nbegin\nB left 11\n"),
                new FakeLoader(board), database, new QuietRenderer());

        manager.start();

        assertEquals("Gep", database.lastWinner);
    }

    @Test
    void savesHumanWinWhenTargetCarLeavesThroughItsExit() {
        FakeDatabase database = new FakeDatabase();
        JatekTabla board = new JatekTabla(6, 12);
        board.addAuto(new Auto("A", 2, 1, 2, true));
        board.addAuto(new Auto("B", 3, 9, 2, true));
        FakeLoader loader = new FakeLoader(board);
        JatekMenedzser manager = new JatekMenedzser(
                new Scanner("Anna\nbegin\nA right 10\n"), loader, database, new QuietRenderer());

        manager.start();

        assertEquals("Anna", database.lastWinner);
        assertEquals(2, loader.loadCalls);
    }

    private JatekMenedzser manager(String input) {
        return manager(input, new FakeDatabase());
    }

    private JatekMenedzser manager(String input, FakeDatabase database) {
        return new JatekMenedzser(new Scanner(input), new FakeLoader(defaultBoard()),
                database, new QuietRenderer());
    }

    private JatekTabla defaultBoard() {
        JatekTabla board = new JatekTabla(6, 12);
        board.addAuto(new Auto("A", 2, 1, 2, true));
        board.addAuto(new Auto("B", 3, 9, 2, true));
        board.addAuto(new Auto("C", 0, 4, 2, false));
        return board;
    }

    private static class FakeLoader extends PalyaFajlKezelo {
        private final JatekTabla board;
        private int loadCalls;

        FakeLoader(JatekTabla board) { this.board = board; }

        @Override
        public JatekTabla load(String file) {
            loadCalls++;
            return boardCopy();
        }

        private JatekTabla boardCopy() {
            JatekTabla copy = new JatekTabla(board.getRows(), board.getCols());
            for (Auto car : board.getAutos()) {
                copy.addAuto(new Auto(car.getId(), car.getRow(), car.getCol(),
                        car.getLength(), car.isHorizontal()));
            }
            return copy;
        }
    }

    private static class FakeDatabase extends EredmenyAdatbazis {
        private String lastWinner;
        private int highScoreCalls;

        FakeDatabase() { super("jdbc:sqlite::memory:"); }

        @Override
        public void addWin(String name) { lastWinner = name; }

        @Override
        public void printTop() { highScoreCalls++; }
    }

    private static class QuietRenderer extends PalyaKirajzolo {
        @Override
        public void print(JatekTabla board) { }
    }
}
