package jeuderole.hero.domain.exception;

public class InvalidHeroNameLengthException extends HeroException {

    public InvalidHeroNameLengthException(int minimum, int maximum) {
        super("The name has to be between " + minimum + " and " + maximum + " characters long.");
    }
}
