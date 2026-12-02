import java.util.ArrayList;
import java.util.List;

public class Board {

    // '~' woda, 'S' statek, 'o' pudło, 'X' trafienie, '#' zatopiony statek
    private int size;
    private char[][] cells;
    private List<Ship> ships = new ArrayList<>();

    public Board(int size) {
        this.size = size;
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
            boolean horizontal = Game.RANDOM.nextBoolean();
            int row = Game.RANDOM.nextInt(size);
            int col = Game.RANDOM.nextInt(size);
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



    public void print(boolean showShips) {
        System.out.print("    ");
        for (int c = 0; c < size; c++) {
            System.out.print((char) ('A' + c) + " ");
        }
        System.out.println();
        for (int r = 0; r < size; r++) {
            System.out.printf("%2d  ", r + 1);
            for (int c = 0; c < size; c++) {
                char ch = cells[r][c];
                if (ch == 'S' && !showShips) {
                    ch = '~';
                }
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }


    public int[] parseCoordinate(String text) {
        if (text == null) {
            return null;
        }
        text = text.trim().toUpperCase();
        if (text.length() < 2 || text.length() > 3) {
            return null;
        }
        int col = text.charAt(0) - 'A';
        int row;
        try {
            row = Integer.parseInt(text.substring(1)) - 1;
        } catch (NumberFormatException e) {
            return null;
        }
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return null;
        }
        return new int[]{row, col};
    }
}
