import java.util.Random;

public class Dice {
    private Random rand = new Random();

    public int roll() {
        return rand.nextInt(6) + 1;
    }

    public int rollStat() {
        return roll() + roll() + roll();
    }
}
