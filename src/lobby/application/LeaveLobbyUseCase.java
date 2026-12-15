package jeuderole.lobby.application;

import jeuderole.lobby.domain.Lobby;
import jeuderole.lobby.domain.LobbyId;
import jeuderole.lobby.domain.LobbyRepository;
import jeuderole.lobby.domain.PlayerId;
import jeuderole.lobby.domain.exception.LobbyAccessDeniedException;

public class LeaveLobbyUseCase {

    private final LobbyRepository lobbyRepository;

    public LeaveLobbyUseCase(LobbyRepository lobbyRepository) {
        this.lobbyRepository = lobbyRepository;
    }

    public void execute(LeaveLobbyCommand command) {
        if (!command.playerId().equals(command.requesterId())) {
            throw new LobbyAccessDeniedException();
        }
        Lobby lobby = lobbyRepository.fetchById(new LobbyId(command.lobbyId()));
        lobby.leave(new PlayerId(command.playerId()));
        lobbyRepository.save(lobby);
    }
}
