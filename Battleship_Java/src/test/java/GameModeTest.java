import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameModeTest {

    @Test
    void trybKlasycznyTworzyPlansze10x10Z20Masztami() {
        Board board = new ClassicMode().createBoard(new Random(42));
        assertEquals(10, board.getSize());
        assertEquals(20, countShipCells(board));
    }

    @Test
    void trybSzybkiTworzyPlansze6x6Z8Masztami() {
        Board board = new QuickMode().createBoard(new Random(42));
        assertEquals(6, board.getSize());
        assertEquals(8, countShipCells(board));
    }

    @Test
    void kazdaPlanszaDostajeWlasnaFlote() {
        GameMode mode = new QuickMode();
        Random random = new Random(42);
        Board first = mode.createBoard(random);
        Board second = mode.createBoard(random);

        for (int r = 0; r < first.getSize(); r++) {
            for (int c = 0; c < first.getSize(); c++) {
                first.shoot(r, c);
            }
        }
        assertTrue(first.allShipsSunk());
        assertFalse(second.allShipsSunk());
    }

    private int countShipCells(Board board) {
        int count = 0;
        for (int r = 0; r < board.getSize(); r++) {
            for (int c = 0; c < board.getSize(); c++) {
                if (board.getCell(r, c) == 'S') {
                    count++;
                }
            }
        }
        return count;
    }
}
