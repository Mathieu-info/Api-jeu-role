package votreprojet.lobby.lobby.application;

import votreprojet.lobby.lobby.domain.LobbyId;
import votreprojet.lobby.lobby.domain.LobbyRepository;

public class GetLobbyUseCase {

    private final LobbyRepository repository;
    private final LobbyOutputMapper outputMapper;

    public GetLobbyUseCase(LobbyRepository repository, LobbyOutputMapper outputMapper) {
        this.repository = repository;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(String lobbyId) {
        return outputMapper.toOutput(repository.fetchById(new LobbyId(lobbyId)));
    }
}
