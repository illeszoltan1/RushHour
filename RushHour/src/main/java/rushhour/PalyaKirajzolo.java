package rushhour;


public class PalyaKirajzolo {
    public void print(JatekTabla board) {
        char[][] grid = new char[board.getRows()][board.getCols()];
        for (int row = 0; row < board.getRows(); row++) {
            for (int col = 0; col < board.getCols(); col++) grid[row][col] = '.';
        }
        for (Auto vehicle : board.getAutos()) {
            for (int i = 0; i < vehicle.getLength(); i++) {
                int row = vehicle.getRow();
                int col = vehicle.getCol();
                if (vehicle.isHorizontal()) {
                    col += i;
                } else {
                    row += i;
                }
                if (row >= 0 && row < board.getRows() && col >= 0 && col < board.getCols()) {
                    grid[row][col] = vehicle.getId().charAt(0);
                }
            }
        }
        System.out.print("     ");
        for (int col = 0; col < board.getCols(); col++) System.out.print((char) ('a' + col) + " ");
        System.out.println();
        for (int row = 0; row < board.getRows(); row++) {
            System.out.printf("%2d   ", row + 1);
            for (int col = 0; col < board.getCols(); col++) System.out.print(grid[row][col] + " ");
            if (row == 2) System.out.print(" > A kijarata");
            if (row == 3) System.out.print(" < B kijarata");
            System.out.println();
        }
    }
}
