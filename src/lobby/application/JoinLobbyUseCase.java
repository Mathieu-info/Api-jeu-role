package jeuderole.lobby.application;

import jeuderole.lobby.domain.*;

public class JoinLobbyUseCase {

    private final LobbyRepository lobbyRepository;
    private final OpenLobbyPolicy openLobbyPolicy;
    private final PlayerDirectory playerDirectory;
    private final LobbyOutputMapper outputMapper;

    public JoinLobbyUseCase(
            LobbyRepository lobbyRepository,
            OpenLobbyPolicy openLobbyPolicy,
            PlayerDirectory playerDirectory,
            LobbyOutputMapper outputMapper) {
        this.lobbyRepository = lobbyRepository;
        this.openLobbyPolicy = openLobbyPolicy;
        this.playerDirectory = playerDirectory;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(JoinLobbyCommand command) {
        PlayerId player = new PlayerId(command.playerId());
        Lobby lobby = lobbyRepository.fetchById(new LobbyId(command.lobbyId()));
        if (!lobby.hasMember(player)) {
            openLobbyPolicy.ensureNotInAnyOpenLobby(player);
        }
        lobby.join(player, playerDirectory.pseudonymOf(player));
        lobbyRepository.save(lobby);
        return outputMapper.toOutput(lobby);
    }
}
