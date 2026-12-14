package jeuderole.hero.domain.exception;

public class InvalidMagicPointsException extends HeroException {

    public InvalidMagicPointsException(int current, int max) {
        super("Magic points must be between 0 and max (" + max + "). Magic entered: " + current);
    }
}
