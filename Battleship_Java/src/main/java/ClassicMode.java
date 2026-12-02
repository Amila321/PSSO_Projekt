import java.util.List;

public class ClassicMode extends GameMode {

    @Override
    public String getName() {
        return "KLASYCZNY";
    }

    @Override
    protected int getBoardSize() {
        return 10;
    }

    @Override
    protected List<Ship> createFleet() {
        return List.of(
                new Ship("Czteromasztowiec", 4),
                new Ship("Trójmasztowiec", 3),
                new Ship("Trójmasztowiec", 3),
                new Ship("Dwumasztowiec", 2),
                new Ship("Dwumasztowiec", 2),
                new Ship("Dwumasztowiec", 2),
                new Ship("Jednomasztowiec", 1),
                new Ship("Jednomasztowiec", 1),
                new Ship("Jednomasztowiec", 1),
                new Ship("Jednomasztowiec", 1));
    }
}
