package votreprojet.lobby.lobby.application;

import java.util.List;
import votreprojet.lobby.lobby.domain.Lobby;
import votreprojet.lobby.lobby.domain.LobbyRepository;

public class ListOpenLobbiesUseCase {

    private final LobbyRepository repository;
    private final LobbyOutputMapper outputMapper;

    public ListOpenLobbiesUseCase(LobbyRepository repository, LobbyOutputMapper outputMapper) {
        this.repository = repository;
        this.outputMapper = outputMapper;
    }

    public List<LobbySummaryOutput> execute() {
        return repository.findAllOpen().stream()
                .filter(Lobby::isJoinable)
                .map(outputMapper::toSummary)
                .toList();
    }
}
