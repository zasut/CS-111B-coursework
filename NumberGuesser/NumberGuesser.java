package NumberGuesser;

public class NumberGuesser {
    private int lowerBound;
    private int upperBound;
    private int originalLower;
    private int originalUpper;

    public NumberGuesser(int lowerBound, int upperBound) {
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        originalLower = lowerBound;
        originalUpper= upperBound;
    }

    public int getCurrentGuess() {
        return (lowerBound + upperBound) / 2;
    }

    public void higher() {
        lowerBound = getCurrentGuess() + 1;
    }

    public void lower() {
        upperBound = getCurrentGuess() - 1;
    }

    public void reset() {
        lowerBound = originalLower;
        upperBound = originalUpper;
    }
}