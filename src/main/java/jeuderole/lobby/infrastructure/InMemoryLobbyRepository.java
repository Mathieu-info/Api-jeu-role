package jeuderole.lobby.infrastructure;

import jeuderole.lobby.domain.Lobby;
import jeuderole.lobby.domain.LobbyId;
import jeuderole.lobby.domain.LobbyRepository;
import jeuderole.lobby.domain.PlayerId;
import jeuderole.lobby.domain.exception.LobbyNotFoundException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InMemoryLobbyRepository implements LobbyRepository {

    private final Map<String, LobbyPersistenceModel> lobbies = new LinkedHashMap<>();
    private final LobbyPersistenceMapper persistenceMapper;

    public InMemoryLobbyRepository(LobbyPersistenceMapper persistenceMapper) {
        this.persistenceMapper = persistenceMapper;
    }

    @Override
    public synchronized void save(Lobby lobby) {
        LobbyPersistenceModel model = persistenceMapper.toPersistence(lobby);
        lobbies.put(model.id(), model);
    }

    @Override
    public synchronized Lobby fetchById(LobbyId id) {
        LobbyPersistenceModel model = lobbies.get(id.value());
        if (model == null) {
            throw new LobbyNotFoundException(id);
        }
        return persistenceMapper.toDomain(model);
    }

    @Override
    public synchronized List<Lobby> findOpenLobbiesWithSeats() {
        return lobbies.values().stream()
                .map(persistenceMapper::toDomain)
                .filter(lobby -> lobby.isOpen() && lobby.hasAvailableSeat())
                .toList();
    }

    @Override
    public synchronized boolean existsOpenLobbyWithMember(PlayerId playerId) {
        return lobbies.values().stream()
                .map(persistenceMapper::toDomain)
                .anyMatch(lobby -> lobby.isOpen() && lobby.hasMember(playerId));
    }
}
