package jeuderole.lobby.application;

import jeuderole.lobby.domain.Lobby;
import jeuderole.lobby.domain.LobbyId;
import jeuderole.lobby.domain.LobbyRepository;
import jeuderole.lobby.domain.PlayerId;

import java.util.List;


public class StartLobbyUseCase {

    private final LobbyRepository lobbyRepository;

    public StartLobbyUseCase(LobbyRepository lobbyRepository) {
        this.lobbyRepository = lobbyRepository;
    }

    public StartedLobbyOutput execute(StartLobbyCommand command) {
        Lobby lobby = lobbyRepository.fetchById(new LobbyId(command.lobbyId()));
        lobby.start(new PlayerId(command.requesterId()));
        lobbyRepository.save(lobby);

        List<StartedLobbyOutput.Participant> participants =
                lobby.members().stream()
                        .map(
                                member ->
                                        new StartedLobbyOutput.Participant(
                                                member.hero().id().value(), member.playerId().value()))
                        .toList();
        return new StartedLobbyOutput(lobby.id().value(), participants);
    }
}
