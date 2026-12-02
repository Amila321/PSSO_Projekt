import java.util.Scanner;
import java.util.random.RandomGenerator;

public class Game {

    private final RandomGenerator random;

    private Scanner scanner = new Scanner(System.in);
    private BoardPrinter boardPrinter = new BoardPrinter(System.out);

    private Board playerBoard;
    private Board computerBoard;
    private ComputerPlayer computer;
    private GameMode gameMode;
    private String difficulty;
    private int playerShots = 0;
    private int playerHits = 0;
    private int computerShots = 0;

    public Game(RandomGenerator random) {
        this.random = random;
    }

    public void start() {
        System.out.println("=== STATKI ===");
        setup();
        while (true) {
            printBoards();
            playerTurn();
            if (computerBoard.allShipsSunk()) {
                finish("GRACZ");
                return;
            }
            computerTurn();
            if (playerBoard.allShipsSunk()) {
                finish("KOMPUTER");
                return;
            }
        }
    }


    private void setup() {
        String modeChoice = "";
        while (!modeChoice.equals("1") && !modeChoice.equals("2")) {
            System.out.print("Wybierz tryb (1 = klasyczny 10x10, 2 = szybki 6x6): ");
            modeChoice = scanner.nextLine().trim();
        }
        String levelChoice = "";
        while (!levelChoice.equals("1") && !levelChoice.equals("2")) {
            System.out.print("Wybierz poziom komputera (1 = łatwy, 2 = trudny): ");
            levelChoice = scanner.nextLine().trim();
        }
        difficulty = levelChoice.equals("1") ? "EASY" : "HARD";

        gameMode = modeChoice.equals("1") ? new ClassicMode() : new QuickMode();
        playerBoard = gameMode.createBoard(random);
        computerBoard = gameMode.createBoard(random);

        ShootingStrategy strategy = difficulty.equals("EASY")
                ? new RandomShootingStrategy(playerBoard.getSize(), random)
                : new HuntAndTargetStrategy(playerBoard.getSize(), random);
        computer = new ComputerPlayer(strategy);
    }


    private void playerTurn() {
        while (true) {
            System.out.print("Twój strzał (np. B5): ");
            String line = scanner.nextLine();
            int[] target = CoordinateNotation.parse(line, computerBoard.getSize());
            if (target == null) {
                System.out.println("Niepoprawne pole, spróbuj jeszcze raz.");
                continue;
            }
            String result = computerBoard.shoot(target[0], target[1]);
            if (result.equals("ALREADY")) {
                System.out.println("W to pole już strzelałeś, spróbuj jeszcze raz.");
                continue;
            }
            playerShots++;
            if (result.equals("MISS")) {
                System.out.println("PUDŁO");
            } else if (result.equals("HIT")) {
                playerHits++;
                System.out.println("TRAFIONY!");
            } else if (result.equals("SUNK")) {
                playerHits++;
                System.out.println("TRAFIONY ZATOPIONY!");
            }
            return;
        }
    }

    private void computerTurn() {
        int[] shot = computer.nextShot();
        String result = playerBoard.shoot(shot[0], shot[1]);
        computer.reportResult(shot[0], shot[1], result);
        computerShots++;

        String coordinate = CoordinateNotation.format(shot[0], shot[1]);
        String text;
        if (result.equals("MISS")) {
            text = "PUDŁO";
        } else if (result.equals("HIT")) {
            text = "TRAFIONY";
        } else if (result.equals("SUNK")) {
            text = "TRAFIONY ZATOPIONY";
        } else {
            text = "pole już ostrzelane";
        }
        System.out.println("Komputer strzela: " + coordinate + " – " + text);
    }

    private void printBoards() {
        System.out.println();
        System.out.println("  PLANSZA KOMPUTERA");
        boardPrinter.print(computerBoard, false);
        System.out.println();
        System.out.println("  TWOJA PLANSZA");
        boardPrinter.print(playerBoard, true);
        System.out.println();
    }


    private void finish(String winner) {
        System.out.println();
        System.out.println("=== KONIEC GRY ===");
        System.out.println("  PLANSZA KOMPUTERA");
        boardPrinter.print(computerBoard, true);
        System.out.println("  TWOJA PLANSZA");
        boardPrinter.print(playerBoard, true);
        System.out.println();

        if (winner.equals("GRACZ")) {
            System.out.println("Wygrałeś!");
        } else {
            System.out.println("Wygrał komputer.");
        }
        int accuracy = playerShots == 0 ? 0 : playerHits * 100 / playerShots;
        System.out.println("Tryb: " + gameMode.getName() + ", poziom: " + difficulty);
        System.out.println("Twoje strzały: " + playerShots + ", trafienia: " + playerHits
                + ", celność: " + accuracy + "%");
        System.out.println("Strzały komputera: " + computerShots);
    }
}
