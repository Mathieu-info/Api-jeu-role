package votreprojet.lobby.lobby.domain;

import java.util.Objects;

public record LobbyMember(String playerId, String pseudonym, HeroSelection hero) {

    public LobbyMember {
        Objects.requireNonNull(playerId);
        Objects.requireNonNull(pseudonym);
    }
    public LobbyMember withHero(HeroSelection hero) {
        return new LobbyMember(playerId, pseudonym, hero);
    }

    public record HeroSelection(String id, String name) {}
}
