package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidLevelException;

public record Level(int value) {

    private static final int MINIMUM = 1;

    public Level {
        if (value < MINIMUM) {
            throw new InvalidLevelException(value, MINIMUM);
        }
    }

    public static Level first() {
        return new Level(MINIMUM);
    }
}
