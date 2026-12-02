import java.util.List;

public class QuickMode extends GameMode {

    @Override
    public String getName() {
        return "SZYBKI";
    }

    @Override
    protected int getBoardSize() {
        return 6;
    }

    @Override
    protected List<Ship> createFleet() {
        return List.of(
                new Ship("Trójmasztowiec", 3),
                new Ship("Dwumasztowiec", 2),
                new Ship("Dwumasztowiec", 2),
                new Ship("Jednomasztowiec", 1));
    }
}
