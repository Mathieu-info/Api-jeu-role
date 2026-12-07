package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidHealthException;

/**
 * DOMAINE — OBJET-VALEUR : points de vie (actuels et maximum).
 *
 * <p>Règles : maximum >= 1 ; 0 <= actuels <= maximum. IMMUABLE : plus tard, "prendre des dégâts"
 * sera une méthode qui RETOURNE un nouveau Health (ex. health.afterDamage(5)).
 */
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

    /** FACTORY METHOD : un héros qui naît a tous ses points de vie. */
    public static Health full(int max) {
        return new Health(max, max);
    }
}
