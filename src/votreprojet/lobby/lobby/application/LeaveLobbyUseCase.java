package votreprojet.lobby.lobby.application;

import votreprojet.lobby.lobby.domain.Lobby;
import votreprojet.lobby.lobby.domain.LobbyId;
import votreprojet.lobby.lobby.domain.LobbyRepository;

public class LeaveLobbyUseCase {

    private final LobbyRepository repository;

    public LeaveLobbyUseCase(LobbyRepository repository) {
        this.repository = repository;
    }

    public void execute(String lobbyId, String requesterId, String targetPlayerId) {
        Lobby lobby = repository.fetchById(new LobbyId(lobbyId));
        lobby.removePlayer(requesterId, targetPlayerId);
        repository.save(lobby);
    }
}
