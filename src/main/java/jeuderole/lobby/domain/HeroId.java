package jeuderole.lobby.domain;

import java.util.Objects;

public record HeroId(String value) {

    public HeroId {
        Objects.requireNonNull(value);
    }
}
