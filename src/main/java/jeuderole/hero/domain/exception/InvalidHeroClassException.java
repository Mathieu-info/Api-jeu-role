package jeuderole.hero.domain.exception;

import java.util.List;

/** DOMAINE — règle brisée : la classe du héros doit exister. */
public class InvalidHeroClassException extends HeroException {

    public InvalidHeroClassException(String label, List<String> allowedLabels) {
        super("The class [" + label + "] is not a valid hero class. Allowed classes: " + allowedLabels + ".");
    }
}
