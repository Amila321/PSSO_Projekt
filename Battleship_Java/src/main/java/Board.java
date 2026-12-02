import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

public class Board {

    // '~' woda, 'S' statek, 'o' pudło, 'X' trafienie, '#' zatopiony statek
    private int size;
    private char[][] cells;
    private List<Ship> ships = new ArrayList<>();
    private final RandomGenerator random;

    public Board(int size, RandomGenerator random) {
        this.size = size;
        this.random = random;
        cells = new char[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                cells[r][c] = '~';
            }
        }
    }

    public int getSize() {
        return size;
    }

    public boolean placeShip(Ship ship, int row, int col, boolean horizontal) {
        for (int i = 0; i < ship.getSize(); i++) {
            int r = horizontal ? row : row + i;
            int c = horizontal ? col + i : col;
            if (r < 0 || r >= size || c < 0 || c >= size) {
                return false;
            }
            if (cells[r][c] != '~') {
                return false;
            }
        }

        for (int i = 0; i < ship.getSize(); i++) {
            int r = horizontal ? row : row + i;
            int c = horizontal ? col + i : col;
            cells[r][c] = 'S';
            ship.addPosition(r, c);
        }
        ships.add(ship);
        return true;
    }

    public boolean placeShipRandomly(Ship ship) {
        for (int attempt = 0; attempt < 10000; attempt++) {
            boolean horizontal = random.nextBoolean();
            int row = random.nextInt(size);
            int col = random.nextInt(size);
            if (placeShip(ship, row, col, horizontal)) {
                return true;
            }
        }
        return false;
    }


    public String shoot(int row, int col) {
        char cell = cells[row][col];
        if (cell == 'o' || cell == 'X' || cell == '#') {
            return "ALREADY";
        }
        if (cell == '~') {
            cells[row][col] = 'o';
            return "MISS";
        }

        for (Ship ship : ships) {
            if (ship.occupies(row, col)) {
                ship.hit();
                cells[row][col] = 'X';
                if (ship.isSunk()) {
                    for (int[] p : ship.getPositions()) {
                        cells[p[0]][p[1]] = '#';
                    }
                    return "SUNK";
                }
                return "HIT";
            }
        }
        return "MISS";
    }

    public boolean wasShot(int row, int col) {
        char cell = cells[row][col];
        return cell == 'o' || cell == 'X' || cell == '#';
    }

    public boolean allShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }

    public char getCell(int row, int col) {
        return cells[row][col];
    }
}
