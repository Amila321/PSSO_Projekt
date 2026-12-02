import java.util.List;
import java.util.random.RandomGenerator;

public abstract class GameMode {

    public abstract String getName();

    protected abstract int getBoardSize();

    // metoda wytwórcza – podklasa decyduje, jakie statki wchodzą w skład floty
    protected abstract List<Ship> createFleet();

    public Board createBoard(RandomGenerator random) {
        Board board = new Board(getBoardSize(), random);
        for (Ship ship : createFleet()) {
            board.placeShipRandomly(ship);
        }
        return board;
    }
}
