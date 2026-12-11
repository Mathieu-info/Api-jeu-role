package votreprojet.lobby.lobby.application;

import votreprojet.lobby.lobby.domain.Lobby;
import votreprojet.lobby.lobby.domain.LobbyFactory;
import votreprojet.lobby.lobby.domain.LobbyRepository;
import votreprojet.lobby.lobby.domain.exception.AlreadyInLobbyException;

public class CreateLobbyUseCase {

    private final LobbyFactory factory;
    private final LobbyRepository repository;
    private final LobbyOutputMapper outputMapper;

    public CreateLobbyUseCase(
            LobbyFactory factory, LobbyRepository repository, LobbyOutputMapper outputMapper) {
        this.factory = factory;
        this.repository = repository;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(String playerId, String pseudonym) {
        if (repository.isPlayerInOpenLobby(playerId)) {
            throw new AlreadyInLobbyException(playerId);
        }
        Lobby lobby = factory.create(playerId, pseudonym);
        repository.save(lobby);
        return outputMapper.toOutput(lobby);
    }
}
