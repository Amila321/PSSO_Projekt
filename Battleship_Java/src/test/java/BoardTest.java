import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BoardTest {


    @Test
    void statekWPlanszyZostajeUstawiony() {
        Board board = new Board(6);
        assertTrue(board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true));
    }

    @Test
    void statekWystajacyPozaPlanszeJestOdrzucany() {
        Board board = new Board(6);
        assertFalse(board.placeShip(new Ship("Trójmasztowiec", 3), 0, 4, true));   // poziomo od E1
        assertFalse(board.placeShip(new Ship("Trójmasztowiec", 3), 4, 0, false));  // pionowo od A5
    }

    @Test
    void statkiNieMogaNaSiebieNachodzic() {
        Board board = new Board(6);
        board.placeShip(new Ship("Trójmasztowiec", 3), 1, 0, true);               // A2-C2
        assertFalse(board.placeShip(new Ship("Dwumasztowiec", 2), 0, 1, false));  // B1-B2
    }


    @Test
    void strzalWWodeToPudlo() {
        Board board = new Board(6);
        board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true);
        assertEquals("MISS", board.shoot(5, 5));
        assertTrue(board.wasShot(5, 5));
    }

    @Test
    void trafienieZatopienieIPowtorzonyStrzal() {
        Board board = new Board(6);
        board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true);   // A1-B1

        assertEquals("HIT", board.shoot(0, 0));
        assertEquals("ALREADY", board.shoot(0, 0));
        assertEquals("SUNK", board.shoot(0, 1));
        assertEquals("ALREADY", board.shoot(0, 1));
    }

    @Test
    void powtorzonePudloToAlready() {
        Board board = new Board(6);
        board.shoot(3, 3);
        assertEquals("ALREADY", board.shoot(3, 3));
    }

    @Test
    void graKonczySieDopieroPoZatopieniuWszystkichStatkow() {
        Board board = new Board(6);
        board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true);   // A1-B1
        board.placeShip(new Ship("Jednomasztowiec", 1), 5, 5, true); // F6

        board.shoot(0, 0);
        board.shoot(0, 1);
        assertFalse(board.allShipsSunk());

        board.shoot(5, 5);
        assertTrue(board.allShipsSunk());
    }


    @Test
    void poprawneWspolrzedne() {
        Board board = new Board(10);
        assertArrayEquals(new int[]{4, 1}, board.parseCoordinate("b5"));
        assertArrayEquals(new int[]{0, 0}, board.parseCoordinate(" A1 "));
        assertArrayEquals(new int[]{9, 9}, board.parseCoordinate("J10"));
    }

    @Test
    void niepoprawneWspolrzedne() {
        Board board = new Board(10);
        assertNull(board.parseCoordinate("K1"));    // kolumna poza planszą
        assertNull(board.parseCoordinate("A11"));   // wiersz poza planszą
        assertNull(board.parseCoordinate("A0"));
        assertNull(board.parseCoordinate("Z9"));
        assertNull(board.parseCoordinate("BB"));
        assertNull(board.parseCoordinate("B"));
        assertNull(board.parseCoordinate(""));
        assertNull(board.parseCoordinate(null));
    }

    @Test
    void wspolrzedneZalezaOdRozmiaruPlanszy() {
        Board small = new Board(6);
        assertArrayEquals(new int[]{5, 5}, small.parseCoordinate("F6"));
        assertNull(small.parseCoordinate("G1"));
        assertNull(small.parseCoordinate("A7"));
    }
}