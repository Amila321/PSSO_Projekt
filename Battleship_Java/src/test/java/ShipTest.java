import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShipTest {

    @Test
    void statekWieKtorePolaZajmuje() {
        Ship ship = new Ship("Dwumasztowiec", 2);
        ship.addPosition(2, 3);
        ship.addPosition(2, 4);

        assertTrue(ship.occupies(2, 3));
        assertTrue(ship.occupies(2, 4));
        assertFalse(ship.occupies(3, 3));
    }

    @Test
    void statekToniePoTrafieniuWszystkichPol() {
        Ship ship = new Ship("Dwumasztowiec", 2);
        assertFalse(ship.isSunk());

        ship.hit();
        assertFalse(ship.isSunk());

        ship.hit();
        assertTrue(ship.isSunk());
    }
}