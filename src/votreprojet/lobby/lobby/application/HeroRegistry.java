package votreprojet.lobby.lobby.application;

import votreprojet.lobby.lobby.domain.LobbyMember;

public interface HeroRegistry {

    LobbyMember.HeroSelection findOwnedHero(
            String heroId,
            String playerId
    );

    boolean isHeroInGame(String heroId);
}
