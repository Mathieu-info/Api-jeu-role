package votreprojet.lobby.lobby.domain;

import java.util.Objects;

public record LobbyMember(String playerId, String pseudonym, HeroSelection hero) {

    public LobbyMember {
        Objects.requireNonNull(playerId);
        Objects.requireNonNull(pseudonym);
    }

    public record HeroSelection(String id, String name) {}
}
