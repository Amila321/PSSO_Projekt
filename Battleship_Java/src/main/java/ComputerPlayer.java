public class ComputerPlayer {

    private final ShootingStrategy strategy;

    public ComputerPlayer(ShootingStrategy strategy) {
        this.strategy = strategy;
    }

    public int[] nextShot() {
        return strategy.nextShot();
    }

    public void reportResult(int row, int col, String result) {
        strategy.reportResult(row, col, result);
    }
}
