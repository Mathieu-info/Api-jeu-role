package jeuderole.hero.domain.exception;

public class InvalidExperiencePointsException extends HeroException {

    public InvalidExperiencePointsException(int value) {
        super("Experience points cannot be negative. Value entered: " + value);
    }
}
