package votreprojet.lobby.lobby.application;

import votreprojet.lobby.lobby.domain.Lobby;
import votreprojet.lobby.lobby.domain.LobbyId;
import votreprojet.lobby.lobby.domain.LobbyMember;
import votreprojet.lobby.lobby.domain.LobbyRepository;
import votreprojet.lobby.lobby.domain.exception.AlreadyInLobbyException;

public class JoinLobbyUseCase {

    private final LobbyRepository repository;
    private final LobbyOutputMapper outputMapper;

    public JoinLobbyUseCase(LobbyRepository repository, LobbyOutputMapper outputMapper) {
        this.repository = repository;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(String lobbyId, String playerId, String pseudonym) {
        Lobby lobby = repository.fetchById(new LobbyId(lobbyId));

        if (!lobby.hasMember(playerId) && repository.isPlayerInOpenLobby(playerId)) {
            throw new AlreadyInLobbyException(playerId);
        }

        lobby.addPlayer(new LobbyMember(playerId, pseudonym, null));
        repository.save(lobby);
        return outputMapper.toOutput(lobby);
    }
}
