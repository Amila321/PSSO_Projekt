import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CoordinateNotationTest {

    @Test
    void poprawneWspolrzedne() {
        assertArrayEquals(new int[]{4, 1}, CoordinateNotation.parse("b5", 10));
        assertArrayEquals(new int[]{0, 0}, CoordinateNotation.parse(" A1 ", 10));
        assertArrayEquals(new int[]{9, 9}, CoordinateNotation.parse("J10", 10));
    }

    @Test
    void niepoprawneWspolrzedne() {
        assertNull(CoordinateNotation.parse("K1", 10));    // kolumna poza planszą
        assertNull(CoordinateNotation.parse("A11", 10));   // wiersz poza planszą
        assertNull(CoordinateNotation.parse("A0", 10));
        assertNull(CoordinateNotation.parse("Z9", 10));
        assertNull(CoordinateNotation.parse("BB", 10));
        assertNull(CoordinateNotation.parse("B", 10));
        assertNull(CoordinateNotation.parse("", 10));
        assertNull(CoordinateNotation.parse(null, 10));
    }

    @Test
    void wspolrzedneZalezaOdRozmiaruPlanszy() {
        assertArrayEquals(new int[]{5, 5}, CoordinateNotation.parse("F6", 6));
        assertNull(CoordinateNotation.parse("G1", 6));
        assertNull(CoordinateNotation.parse("A7", 6));
    }

    @Test
    void formatJestOdwrotnosciaParsowania() {
        assertEquals("A1", CoordinateNotation.format(0, 0));
        assertEquals("B5", CoordinateNotation.format(4, 1));
        assertEquals("J10", CoordinateNotation.format(9, 9));
    }
}
