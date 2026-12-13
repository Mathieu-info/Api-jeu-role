package votreprojet.lobby.lobby.application;

import votreprojet.lobby.lobby.domain.Lobby;
import votreprojet.lobby.lobby.domain.LobbyMember;
import votreprojet.lobby.lobby.domain.LobbyRepository;
import votreprojet.lobby.lobby.domain.LobbyState;
import votreprojet.lobby.lobby.domain.LobbyId;
import votreprojet.lobby.lobby.domain.exception.ForbiddenLobbyActionException;
import votreprojet.lobby.lobby.domain.exception.GameAlreadyStartedException;
import votreprojet.lobby.lobby.domain.exception.PlayerNotInLobbyException;

public class SelectionHero {

    private final LobbyRepository lobbyRepository;
    private final HeroRegistry heroRegistry;

    public SelectionHero(
            LobbyRepository lobbyRepository,
            HeroRegistry heroRegistry) {
        this.lobbyRepository = lobbyRepository;
        this.heroRegistry = heroRegistry;
    }

    public void execute(
            String lobbyId,
            String requesterId,
            String playerId,
            String heroId) {

        if (!requesterId.equals(playerId)) {
            throw new ForbiddenLobbyActionException(
                    "Un joueur ne peut choisir un héros que pour lui-même.");
        }

        Lobby lobby = lobbyRepository.fetchById(new LobbyId(lobbyId));

        if (lobby.state() != LobbyState.OPEN) {
            throw new GameAlreadyStartedException(lobby.id());
        }

        if (!lobby.hasMember(playerId)) {
            throw new PlayerNotInLobbyException(lobby.id(), playerId);
        }

        LobbyMember.HeroSelection hero =
                heroRegistry.findOwnedHero(heroId, playerId);

        if (heroRegistry.isHeroInGame(heroId)) {
            throw new ForbiddenLobbyActionException(
                    "Ce héros participe déjà à une partie.");
        }

        lobby.selectHero(playerId, hero);

        lobbyRepository.save(lobby);
    }
}
