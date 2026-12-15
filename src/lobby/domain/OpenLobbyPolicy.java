package jeuderole.lobby.domain;

import jeuderole.lobby.domain.exception.AlreadyInLobbyException;


public class OpenLobbyPolicy {

    private final LobbyRepository lobbyRepository;

    public OpenLobbyPolicy(LobbyRepository lobbyRepository) {
        this.lobbyRepository = lobbyRepository;
    }

    public void ensureNotInAnyOpenLobby(PlayerId playerId) {
        if (lobbyRepository.existsOpenLobbyWithMember(playerId)) {
            throw new AlreadyInLobbyException();
        }
    }
}
