package votreprojet.lobby.lobby.domain;

import java.util.List;

public interface LobbyRepository {
    void save(Lobby lobby);
    Lobby fetchById(LobbyId id);
    boolean isPlayerInOpenLobby(String playerId);
    List<Lobby> findAllOpen();
}
