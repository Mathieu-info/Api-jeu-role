package jeuderole.lobby.domain;

import java.util.Objects;
import java.util.UUID;

public record LobbyId(String value) {

    public LobbyId {
        Objects.requireNonNull(value);
    }

    public static LobbyId generate() {
        return new LobbyId("l-" + UUID.randomUUID().toString().substring(0, 8));
    }
}
