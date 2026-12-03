package RandomGuesser;

public class NumberGuesser {
    protected int low;
    protected int high;
    private int originalLow;
    private int originalHigh;

    public NumberGuesser(int lowerBound, int upperBound) {
        low = lowerBound;
        high = upperBound;
        originalLow = lowerBound;
        originalHigh = upperBound;
    }

    public void higher() {
        low = getCurrentGuess() + 1;
    }

    public void lower() {
        high = getCurrentGuess() - 1;
    }

    public int getCurrentGuess() {
        return (low + high) / 2;
    }

    public void reset() {
        low = originalLow;
        high = originalHigh;
    }
}
