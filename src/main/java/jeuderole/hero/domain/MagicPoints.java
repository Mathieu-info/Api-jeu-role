package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidMagicPointsException;

public record MagicPoints(int current, int max) {

    public MagicPoints {
        if (max < 0 || current < 0 || current > max) {
            throw new InvalidMagicPointsException(current, max);
        }
    }

    public static MagicPoints full(int max) {
        return new MagicPoints(max, max);
    }
}
