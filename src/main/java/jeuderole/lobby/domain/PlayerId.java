package jeuderole.lobby.domain;

import java.util.Objects;

public record PlayerId(String value) {

    public PlayerId {
        Objects.requireNonNull(value);
    }
}
