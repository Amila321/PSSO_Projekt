import java.util.random.RandomGenerator;

public abstract class ShootingStrategy {

    protected final int size;
    protected final boolean[][] tried;
    private final RandomGenerator random;

    protected ShootingStrategy(int size, RandomGenerator random) {
        this.size = size;
        this.tried = new boolean[size][size];
        this.random = random;
    }

    public abstract int[] nextShot();

    public void reportResult(int row, int col, String result) {
        // domyślnie strategia ignoruje wynik strzału
    }

    protected int[] randomUntried() {
        while (true) {
            int row = random.nextInt(size);
            int col = random.nextInt(size);
            if (!tried[row][col]) {
                tried[row][col] = true;
                return new int[]{row, col};
            }
        }
    }
}
