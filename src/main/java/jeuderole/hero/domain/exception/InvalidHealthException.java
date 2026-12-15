package jeuderole.hero.domain.exception;

public class InvalidHealthException extends HeroException {

    private InvalidHealthException(String message) {
        super(message);
    }

    public static InvalidHealthException maxBelowMinimum(int max, int minimum) {
        return new InvalidHealthException(
                "Max health must be at least " + minimum + ". Max health entered: " + max);
    }

    public static InvalidHealthException currentOutOfRange(int current, int max) {
        return new InvalidHealthException(
                "Health must be between 0 and " + max + ". Health entered: " + current);
    }
}
