import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Random;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BoardPrinterTest {

    private static final String NL = System.lineSeparator();

    @Test
    void ukrywaStatkiPrzeciwnikaAlePokazujeStrzaly() {
        Board board = new Board(3, new Random(42));
        board.placeShip(new Ship("Dwumasztowiec", 2), 0, 0, true);   // A1-B1
        board.shoot(0, 0);                                           // trafienie A1
        board.shoot(2, 2);                                           // pudło C3

        assertEquals("    A B C " + NL
                + " 1  X ~ ~ " + NL
                + " 2  ~ ~ ~ " + NL
                + " 3  ~ ~ o " + NL, render(board, false));

        assertEquals("    A B C " + NL
                + " 1  X S ~ " + NL
                + " 2  ~ ~ ~ " + NL
                + " 3  ~ ~ o " + NL, render(board, true));
    }

    private String render(Board board, boolean showShips) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        new BoardPrinter(new PrintStream(buffer, true, StandardCharsets.UTF_8)).print(board, showShips);
        return buffer.toString(StandardCharsets.UTF_8);
    }
}
