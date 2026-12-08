package rushhour;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LepesEllenorzo {
    private final JatekTabla board;
    private final Random random;

    public LepesEllenorzo(JatekTabla board) { this(board, new Random()); }

    public LepesEllenorzo(JatekTabla board, Random random) {
        this.board = board;
        this.random = random;
    }

    public JatekTabla getJatekTabla() { return board; }

    public boolean isEmpty(int row, int col, Auto moving) {
        if (row < 0 || row >= board.getRows() || col < 0 || col >= board.getCols()) return false;
        for (Auto vehicle : board.getAutos()) {
            if (vehicle == moving) continue;
            for (int i = 0; i < vehicle.getLength(); i++) {
                int r = vehicle.getRow();
                int c = vehicle.getCol();
                if (vehicle.isHorizontal()) {
                    c += i;
                } else {
                    r += i;
                }
                if (r == row && c == col) return false;
            }
        }
        return true;
    }

    public boolean move(Auto vehicle, int steps) {
        if (vehicle == null || steps == 0) return false;
        int direction = 1;
        if (steps < 0) direction = -1;
        int originalRow = vehicle.getRow();
        int originalCol = vehicle.getCol();
        for (int i = 0; i < Math.abs(steps); i++) {
            int nextRow = vehicle.getRow();
            int nextCol = vehicle.getCol();
            if (vehicle.isHorizontal()) {
                if (direction > 0) nextCol += vehicle.getLength();
                else nextCol--;
            } else {
                if (direction > 0) nextRow += vehicle.getLength();
                else nextRow--;
            }

            boolean leavingA = vehicle.getId().equals("A") && vehicle.isHorizontal()
                    && vehicle.getRow() == 2 && direction > 0 && nextCol >= board.getCols();
            boolean leavingB = vehicle.getId().equals("B") && vehicle.isHorizontal()
                    && vehicle.getRow() == 3 && direction < 0 && nextCol < 0;
            if (leavingA || leavingB) {
                vehicle.move(direction);
                continue;
            }
            if (!isEmpty(nextRow, nextCol, vehicle)) {
                vehicle.setRow(originalRow);
                vehicle.setCol(originalCol);
                return false;
            }
            vehicle.move(direction);
        }
        return true;
    }

    public boolean isWin(String id) {
        Auto vehicle = board.findAuto(id);
        if (vehicle == null || !vehicle.isHorizontal()) return false;
        if (id.equalsIgnoreCase("A")) return vehicle.getCol() + vehicle.getLength() > board.getCols();
        if (id.equalsIgnoreCase("B")) return vehicle.getCol() + vehicle.getLength() <= 0;
        return false;
    }

    public List<String> validMoves() {
        List<String> moves = new ArrayList<>();
        for (Auto vehicle : board.getAutos()) {
            for (int step = -board.getCols(); step <= board.getCols(); step++) {
                if (step == 0) continue;
                JatekTabla copy = copyJatekTabla();
                Auto copied = copy.findAuto(vehicle.getId());
                if (new LepesEllenorzo(copy).move(copied, step)) {
                    moves.add(vehicle.getId() + " " + step);
                }
            }
        }
        return moves;
    }

    public String randomMove() {
        List<String> moves = validMoves();
        if (moves.isEmpty()) return null;
        return moves.get(random.nextInt(moves.size()));
    }

    private JatekTabla copyJatekTabla() {
        JatekTabla copy = new JatekTabla(board.getRows(), board.getCols());
        for (Auto vehicle : board.getAutos()) {
            copy.addAuto(new Auto(vehicle.getId(), vehicle.getRow(), vehicle.getCol(),
                    vehicle.getLength(), vehicle.isHorizontal()));
        }
        return copy;
    }
}
