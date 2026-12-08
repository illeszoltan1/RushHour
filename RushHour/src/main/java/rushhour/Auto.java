package rushhour;


import java.util.Objects;

public class Auto {
    private final String id;
    private final int length;
    private final boolean horizontal;
    private int row;
    private int col;

    public Auto(String id, int row, int col, int length, boolean horizontal) {
        if (id == null || id.isBlank() || row < 0 || col < 0 || length < 2) {
            throw new IllegalArgumentException("Invalid vehicle data");
        }
        this.id = id.toUpperCase();
        this.row = row;
        this.col = col;
        this.length = length;
        this.horizontal = horizontal;
    }

    public String getId() { return id; }
    public int getRow() { return row; }
    public int getCol() { return col; }
    public int getLength() { return length; }
    public boolean isHorizontal() { return horizontal; }
    public void setRow(int row) { this.row = row; }
    public void setCol(int col) { this.col = col; }

    public void move(int steps) {
        if (horizontal) col += steps;
        else row += steps;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Auto vehicle)) return false;
        return row == vehicle.row && col == vehicle.col && length == vehicle.length
                && horizontal == vehicle.horizontal && id.equals(vehicle.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, row, col, length, horizontal);
    }

    @Override
    public String toString() {
        return id + "(" + row + "," + col + "," + length + ")";
    }
}
