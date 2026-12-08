package rushhour;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JatekTabla {
    private final int rows;
    private final int cols;
    private final List<Auto> vehicles = new ArrayList<>();

    public JatekTabla(int rows, int cols) {
        if (rows < 1 || cols < 1) throw new IllegalArgumentException("Invalid board size");
        this.rows = rows;
        this.cols = cols;
    }

    public void addAuto(Auto vehicle) {
        if (vehicle == null || findAuto(vehicle.getId()) != null) {
            throw new IllegalArgumentException("Invalid or duplicate vehicle");
        }
        vehicles.add(vehicle);
    }

    public List<Auto> getAutos() { return Collections.unmodifiableList(vehicles); }
    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public Auto findAuto(String id) {
        for (Auto vehicle : vehicles) {
            if (vehicle.getId().equalsIgnoreCase(id)) return vehicle;
        }
        return null;
    }
}
