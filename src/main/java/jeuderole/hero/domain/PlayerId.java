package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.InvalidPlayerIdException;

public record PlayerId(String value) {

    public PlayerId {
        if (value == null || value.isBlank()) {
            throw new InvalidPlayerIdException();
        }
    }
}
