package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidMagicPointsException;

/** DOMAINE — OBJET-VALEUR : points de magie (actuels et maximum). Le maximum peut être 0. */
public record MagicPoints(int current, int max) {

    public MagicPoints {
        if (max < 0 || current < 0 || current > max) {
            throw new InvalidMagicPointsException(current, max);
        }
    }

    /** FACTORY METHOD : un héros qui naît a toute sa magie. */
    public static MagicPoints full(int max) {
        return new MagicPoints(max, max);
    }
}
