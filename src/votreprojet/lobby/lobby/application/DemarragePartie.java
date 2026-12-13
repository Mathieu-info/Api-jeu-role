
package votreprojet.lobby.lobby.application;

import votreprojet.lobby.lobby.domain.Lobby;
import votreprojet.lobby.lobby.domain.LobbyId;
import votreprojet.lobby.lobby.domain.LobbyRepository;
import votreprojet.lobby.lobby.domain.exception.ForbiddenLobbyActionException;

public class DemarragePartie {

    private final LobbyRepository lobbyRepository;
    private final HeroRegistry heroRegistry;

    public DemarragePartie(
            LobbyRepository lobbyRepository,
            HeroRegistry heroRegistry) {
        this.lobbyRepository = lobbyRepository;
        this.heroRegistry = heroRegistry;
    }

    public void execute(String lobbyId, String requesterId) {

        Lobby lobby = lobbyRepository.fetchById(new LobbyId(lobbyId));

        if (!lobby.isHost(requesterId)) {
            throw new ForbiddenLobbyActionException(
                    "Seul l'hôte peut démarrer la partie.");
        }

        for (var member : lobby.members()) {
            if (heroRegistry.isHeroInGame(member.hero().id())) {
                throw new IllegalStateException(
                        "Un héros participe déjà à une autre partie.");
            }
        }

        lobby.start();

        lobbyRepository.save(lobby);
    }
}
