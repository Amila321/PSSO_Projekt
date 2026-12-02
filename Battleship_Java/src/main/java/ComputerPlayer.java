import java.util.ArrayList;
import java.util.List;

public class ComputerPlayer {

    private String difficulty;
    private int size;
    private boolean[][] tried;
    private List<int[]> targets = new ArrayList<>();

    public ComputerPlayer(String difficulty, int size) {
        this.difficulty = difficulty;
        this.size = size;
        this.tried = new boolean[size][size];
    }

    public int[] nextShot() {
        if (difficulty.equals("EASY")) {
            return randomUntried();
        } else {
            while (!targets.isEmpty()) {
                int[] t = targets.remove(0);
                if (!tried[t[0]][t[1]]) {
                    tried[t[0]][t[1]] = true;
                    return t;
                }
            }
            return randomUntried();
        }
    }

    public void reportResult(int row, int col, String result) {
        if (difficulty.equals("HARD")) {
            if (result.equals("HIT")) {
                addNeighbours(row, col);
            }
            if (result.equals("SUNK")) {
                targets.clear();
            }
        }
    }

    private int[] randomUntried() {
        while (true) {
            int row = Game.RANDOM.nextInt(size);
            int col = Game.RANDOM.nextInt(size);
            if (!tried[row][col]) {
                tried[row][col] = true;
                return new int[]{row, col};
            }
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
