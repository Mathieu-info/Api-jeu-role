package votreprojet.lobby.lobby.infrastructure;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import votreprojet.lobby.lobby.domain.Lobby;
import votreprojet.lobby.lobby.domain.LobbyId;
import votreprojet.lobby.lobby.domain.LobbyRepository;
import votreprojet.lobby.lobby.domain.LobbyState;
import votreprojet.lobby.lobby.domain.exception.LobbyNotFoundException;

public class InMemoryLobbyRepository implements LobbyRepository {

    private final Map<String, LobbyPersistenceModel> storage = new ConcurrentHashMap<>();
    private final LobbyPersistenceMapper mapper;

    public InMemoryLobbyRepository(LobbyPersistenceMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public void save(Lobby lobby) {
        LobbyPersistenceModel model = mapper.toPersistence(lobby);
        storage.put(model.id(), model);
    }

    @Override
    public Lobby fetchById(LobbyId id) {
        LobbyPersistenceModel model = storage.get(id.value());
        if (model == null) {
            throw new LobbyNotFoundException(id);
        }
        return mapper.toDomain(model);
    }

    @Override
    public boolean isPlayerInOpenLobby(String playerId) {
        return storage.values().stream()
                .map(mapper::toDomain)
                .anyMatch(l -> l.state() == LobbyState.OPEN && l.hasMember(playerId));
    }

    @Override
    public List<Lobby> findAllOpen() {
        return storage.values().stream()
                .map(mapper::toDomain)
                .filter(l -> l.state() == LobbyState.OPEN)
                .toList();
    }
}
