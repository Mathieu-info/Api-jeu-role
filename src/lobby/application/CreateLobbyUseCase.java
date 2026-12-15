package jeuderole.lobby.application;

import jeuderole.lobby.domain.*;

public class CreateLobbyUseCase {

    private final LobbyFactory lobbyFactory;
    private final LobbyRepository lobbyRepository;
    private final PlayerDirectory playerDirectory;
    private final LobbyOutputMapper outputMapper;

    public CreateLobbyUseCase(
            LobbyFactory lobbyFactory,
            LobbyRepository lobbyRepository,
            PlayerDirectory playerDirectory,
            LobbyOutputMapper outputMapper) {
        this.lobbyFactory = lobbyFactory;
        this.lobbyRepository = lobbyRepository;
        this.playerDirectory = playerDirectory;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(CreateLobbyCommand command) {
        PlayerId host = new PlayerId(command.playerId());
        Lobby lobby = lobbyFactory.create(host, playerDirectory.pseudonymOf(host));
        lobbyRepository.save(lobby);
        return outputMapper.toOutput(lobby);
    }
}
