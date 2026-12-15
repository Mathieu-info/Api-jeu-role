package jeuderole.player.infrastructure;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import jeuderole.player.domain.Email;
import jeuderole.player.domain.Player;
import jeuderole.player.domain.PlayerId;
import jeuderole.player.domain.PlayerRepository;
import jeuderole.player.domain.Pseudonym;
import jeuderole.player.domain.exception.PlayerNotFoundException;

public class InMemoryPlayerRepository implements PlayerRepository {

    private final Map<String, PlayerPersistenceModel> players = new ConcurrentHashMap<>();
    private final PlayerPersistenceMapper persistenceMapper;

    public InMemoryPlayerRepository(PlayerPersistenceMapper persistenceMapper) {
        this.persistenceMapper = persistenceMapper;
    }

    @Override
    public void save(Player player) {
        PlayerPersistenceModel model = persistenceMapper.toPersistence(player);
        players.put(model.id(), model);
    }

    @Override
    public Player fetchById(PlayerId id) {
        PlayerPersistenceModel model = players.get(id.value());
        if (model == null) {
            throw new PlayerNotFoundException(id);
        }
        return persistenceMapper.toDomain(model);
    }

    @Override
    public Optional<Player> findByEmail(Email email) {
        return players.values().stream()
                .filter(model -> model.email().equalsIgnoreCase(email.value()))
                .findFirst()
                .map(persistenceMapper::toDomain);
    }

    @Override
    public boolean existsByPseudonym(Pseudonym pseudonym) {
        return players.values().stream()
                .anyMatch(model -> model.pseudonym().equalsIgnoreCase(pseudonym.value()));
    }

    @Override
    public boolean existsByEmail(Email email) {
        return players.values().stream()
                .anyMatch(model -> model.email().equalsIgnoreCase(email.value()));
    }
}
