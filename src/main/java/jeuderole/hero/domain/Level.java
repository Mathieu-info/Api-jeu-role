package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidLevelException;

/** DOMAINE — OBJET-VALEUR : le niveau du héros (minimum 1). Immuable : on ne le modifie pas. */
public record Level(int value) {

    private static final int MINIMUM = 1;

    public Level {
        if (value < MINIMUM) {
            throw new InvalidLevelException(value, MINIMUM);
        }
    }

    /** FACTORY METHOD : le niveau d'un héros qui vient de naître. */
    public static Level first() {
        return new Level(MINIMUM);
    }
}
