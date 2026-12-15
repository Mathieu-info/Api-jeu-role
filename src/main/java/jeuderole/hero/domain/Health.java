package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidHealthException;

public record Health(int current, int max) {

    private static final int MINIMUM_MAX = 1;

    public Health {
        if (max < MINIMUM_MAX) {
            throw InvalidHealthException.maxBelowMinimum(max, MINIMUM_MAX);
        }
        if (current < 0 || current > max) {
            throw InvalidHealthException.currentOutOfRange(current, max);
        }
    }

    public static Health full(int max) {
        return new Health(max, max);
    }
}
