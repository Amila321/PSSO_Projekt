public final class CoordinateNotation {

    private CoordinateNotation() {
    }

    public static int[] parse(String text, int boardSize) {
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
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return null;
        }
        return new int[]{row, col};
    }

    public static String format(int row, int col) {
        return "" + (char) ('A' + col) + (row + 1);
    }
}
