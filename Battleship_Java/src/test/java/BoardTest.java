import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.random.RandomGenerator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BoardTest {


    @Test
    void statekWPlanszyZostajeUstawiony() {
        Board board = new Board(6, new Random(42));
        assertTrue(board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true));
    }

    @Test
    void statekWystajacyPozaPlanszeJestOdrzucany() {
        Board board = new Board(6, new Random(42));
        assertFalse(board.placeShip(new Ship("Trójmasztowiec", 3), 0, 4, true));   // poziomo od E1
        assertFalse(board.placeShip(new Ship("Trójmasztowiec", 3), 4, 0, false));  // pionowo od A5
    }

    @Test
    void statkiNieMogaNaSiebieNachodzic() {
        Board board = new Board(6, new Random(42));
        board.placeShip(new Ship("Trójmasztowiec", 3), 1, 0, true);               // A2-C2
        assertFalse(board.placeShip(new Ship("Dwumasztowiec", 2), 0, 1, false));  // B1-B2
    }


    @Test
    void strzalWWodeToPudlo() {
        Board board = new Board(6, new Random(42));
        board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true);
        assertEquals("MISS", board.shoot(5, 5));
        assertTrue(board.wasShot(5, 5));
    }

    @Test
    void trafienieZatopienieIPowtorzonyStrzal() {
        Board board = new Board(6, new Random(42));
        board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true);   // A1-B1

        assertEquals("HIT", board.shoot(0, 0));
        assertEquals("ALREADY", board.shoot(0, 0));
        assertEquals("SUNK", board.shoot(0, 1));
        assertEquals("ALREADY", board.shoot(0, 1));
    }

    @Test
    void powtorzonePudloToAlready() {
        Board board = new Board(6, new Random(42));
        board.shoot(3, 3);
        assertEquals("ALREADY", board.shoot(3, 3));
    }

    @Test
    void graKonczySieDopieroPoZatopieniuWszystkichStatkow() {
        Board board = new Board(6, new Random(42));
        board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true);   // A1-B1
        board.placeShip(new Ship("Jednomasztowiec", 1), 5, 5, true); // F6

        board.shoot(0, 0);
        board.shoot(0, 1);
        assertFalse(board.allShipsSunk());

        board.shoot(5, 5);
        assertTrue(board.allShipsSunk());
    }

    @Test
    void losoweUstawianieKorzystaZWstrzyknietegoGeneratora() {
        RandomGenerator zawszeA1Poziomo = new RandomGenerator() {
            @Override public long nextLong() { return 0; }
            @Override public boolean nextBoolean() { return true; }
            @Override public int nextInt(int bound) { return 0; }
        };
        Board board = new Board(6, zawszeA1Poziomo);

        assertTrue(board.placeShipRandomly(new Ship("Trójmasztowiec", 3)));
        assertEquals('S', board.getCell(0, 0));
        assertEquals('S', board.getCell(0, 1));
        assertEquals('S', board.getCell(0, 2));
        assertEquals('~', board.getCell(1, 0));
    }
}