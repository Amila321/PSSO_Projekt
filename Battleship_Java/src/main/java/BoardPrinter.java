import java.io.PrintStream;

public class BoardPrinter {

    private final PrintStream out;

    public BoardPrinter(PrintStream out) {
        this.out = out;
    }

    public void print(Board board, boolean showShips) {
        int size = board.getSize();
        out.print("    ");
        for (int c = 0; c < size; c++) {
            out.print((char) ('A' + c) + " ");
        }
        out.println();
        for (int r = 0; r < size; r++) {
            out.printf("%2d  ", r + 1);
            for (int c = 0; c < size; c++) {
                char ch = board.getCell(r, c);
                if (ch == 'S' && !showShips) {
                    ch = '~';
                }
                out.print(ch + " ");
            }
            out.println();
        }
    }
}
