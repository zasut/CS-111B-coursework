package RandomGuesser;

import java.util.Random;

public class RandomNumberGuesser extends NumberGuesser {
    private Random rand = new Random();
    private int currentGuess;
    private boolean hasGuess = false;

    public RandomNumberGuesser(int lowerBound, int upperBound) {
        super(lowerBound, upperBound);
    }

    @Override
    public int getCurrentGuess() {
        if (!hasGuess) {
            currentGuess = rand.nextInt(high - low + 1) + low;
            hasGuess = true;
        }
        return currentGuess;
    }

    @Override
    public void higher() {
        low = getCurrentGuess() + 1;
        hasGuess = false;
    }

    @Override
    public void lower() {
        high = getCurrentGuess() - 1;
        hasGuess = false;
    }

    @Override
    public void reset() {
        super.reset();
        hasGuess = false;
    }
}
