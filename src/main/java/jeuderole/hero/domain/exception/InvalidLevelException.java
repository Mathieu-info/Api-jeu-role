package jeuderole.hero.domain.exception;

public class InvalidLevelException extends HeroException {

    public InvalidLevelException(int level, int minimum) {
        super("Level must be at least " + minimum + ". Level entered: " + level);
    }
}
