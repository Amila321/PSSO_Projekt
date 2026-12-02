import java.util.random.RandomGenerator;

// poziom łatwy: zawsze losowe, jeszcze nieostrzelane pole
public class RandomShootingStrategy extends ShootingStrategy {

    public RandomShootingStrategy(int size, RandomGenerator random) {
        super(size, random);
    }

    @Override
    public int[] nextShot() {
        return randomUntried();
    }
}
