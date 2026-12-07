package jeuderole.hero.domain.exception;

/** DOMAINE — règle brisée : les points d'expérience ne sont jamais négatifs. */
public class InvalidExperiencePointsException extends HeroException {

    public InvalidExperiencePointsException(int value) {
        super("Experience points cannot be negative. Value entered: " + value);
    }
}
