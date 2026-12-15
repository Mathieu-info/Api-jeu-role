package jeuderole.player.domain;

import java.util.Objects;

public record PasswordHash(String value) {

    public PasswordHash {
        Objects.requireNonNull(value);
    }

    @Override
    public String toString() {
        return "PasswordHash[****]";
    }
}
