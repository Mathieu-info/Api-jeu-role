package jeuderole.hero.domain.exception;

/** DOMAINE — règle brisée : 0 <= points de magie <= maximum (le maximum peut être 0). */
public class InvalidMagicPointsException extends HeroException {

    public InvalidMagicPointsException(int current, int max) {
        super("Magic points must be between 0 and max (" + max + "). Magic entered: " + current);
    }
}
