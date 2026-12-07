package jeuderole.hero.domain.exception;

/** DOMAINE — règle brisée : la longueur du nom d'un héros. */
public class InvalidHeroNameLengthException extends HeroException {

    public InvalidHeroNameLengthException(int minimum, int maximum) {
        super("The name has to be between " + minimum + " and " + maximum + " characters long.");
    }
}
