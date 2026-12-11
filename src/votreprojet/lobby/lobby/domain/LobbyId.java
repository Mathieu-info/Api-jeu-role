package votreprojet.lobby.lobby.domain;

import java.util.UUID;

public record LobbyId(String value) {

    public LobbyId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("LobbyId ne peut pas être vide.");
        }
    }

    public static LobbyId generate() {
        return new LobbyId("l-" + UUID.randomUUID().toString().substring(0, 4));
    }
}
