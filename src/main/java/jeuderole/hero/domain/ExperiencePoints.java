package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidExperiencePointsException;

public record ExperiencePoints(int value) {

    private static final int MINIMUM = 0;

    public ExperiencePoints {
        if (value < MINIMUM) {
            throw new InvalidExperiencePointsException(value);
        }
    }

    public static ExperiencePoints none() {
        return new ExperiencePoints(MINIMUM);
    }
}
