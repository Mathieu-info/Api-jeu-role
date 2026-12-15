package jeuderole.player.domain;

import java.util.Objects;
import java.util.UUID;

public record PlayerId(String value) {

    public PlayerId {
        Objects.requireNonNull(value);
    }

    public static PlayerId generate() {
        return new PlayerId("p-" + UUID.randomUUID().toString().substring(0, 8));
    }
}
