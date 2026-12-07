package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidExperiencePointsException;

/** DOMAINE — OBJET-VALEUR : les points d'expérience (0 ou plus). */
public record ExperiencePoints(int value) {

    private static final int MINIMUM = 0;

    public ExperiencePoints {
        if (value < MINIMUM) {
            throw new InvalidExperiencePointsException(value);
        }
    }

    /** FACTORY METHOD : un héros qui vient de naître n'a aucune expérience. */
    public static ExperiencePoints none() {
        return new ExperiencePoints(MINIMUM);
    }
}
