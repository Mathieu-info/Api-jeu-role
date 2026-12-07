package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidPlayerIdException;

/** DOMAINE — OBJET-VALEUR : le joueur à qui appartient le héros (remplace l'ancien "lienJoueur"). */
public record PlayerId(String value) {

    public PlayerId {
        if (value == null || value.isBlank()) {
            throw new InvalidPlayerIdException();
        }
    }
}
