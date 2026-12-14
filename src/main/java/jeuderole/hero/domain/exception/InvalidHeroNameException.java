package jeuderole.hero.domain.exception;

public class InvalidHeroNameException extends HeroException {

    public InvalidHeroNameException(String name) {
        super("The name [" + name + "] contains illegal characters. Only letters and single spaces are allowed.");
    }
}
