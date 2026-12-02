import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

// poziom trudny: po trafieniu ostrzeliwuje sąsiednie pola, aż statek zatonie
public class HuntAndTargetStrategy extends ShootingStrategy {

    private final List<int[]> targets = new ArrayList<>();

    public HuntAndTargetStrategy(int size, RandomGenerator random) {
        super(size, random);
    }

    @Override
    public int[] nextShot() {
        while (!targets.isEmpty()) {
            int[] t = targets.remove(0);
            if (!tried[t[0]][t[1]]) {
                tried[t[0]][t[1]] = true;
                return t;
            }
        }
        return randomUntried();
    }

    @Override
    public void reportResult(int row, int col, String result) {
        if (result.equals("HIT")) {
            addNeighbours(row, col);
        }
        if (result.equals("SUNK")) {
            targets.clear();
        }
    }

    private void addNeighbours(int row, int col) {
        addTarget(row - 1, col);   // góra
        addTarget(row + 1, col);   // dół
        addTarget(row, col - 1);   // lewo
        addTarget(row, col + 1);   // prawo
    }

    private void addTarget(int row, int col) {
        if (row >= 0 && row < size && col >= 0 && col < size && !tried[row][col]) {
            targets.add(new int[]{row, col});
        }
    }
}
