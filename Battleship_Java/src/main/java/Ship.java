import java.util.ArrayList;
import java.util.List;

public class Ship {

    private String name;
    private int size;
    private List<int[]> positions = new ArrayList<>();
    private int hits = 0;

    public Ship(String name, int size) {
        this.name = name;
        this.size = size;
    }

    public void addPosition(int row, int col) {
        positions.add(new int[]{row, col});
    }

    public boolean occupies(int row, int col) {
        for (int[] p : positions) {
            if (p[0] == row && p[1] == col) {
                return true;
            }
        }
        return false;
    }

    public void hit() {
        hits++;
    }

    public boolean isSunk() {
        return hits >= size;
    }

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    public List<int[]> getPositions() {
        return positions;
    }
}
