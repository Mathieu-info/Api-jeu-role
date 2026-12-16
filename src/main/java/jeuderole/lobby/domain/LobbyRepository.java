package jeuderole.lobby.domain;

import java.util.List;

public interface LobbyRepository {

    void save(Lobby lobby);

    Lobby fetchById(LobbyId id);

    List<Lobby> findOpenLobbiesWithSeats();

    boolean existsOpenLobbyWithMember(PlayerId playerId);
}
