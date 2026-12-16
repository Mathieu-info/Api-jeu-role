package jeuderole.game.infrastructure;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jeuderole.game.domain.Game;
import jeuderole.game.domain.GameId;
import jeuderole.game.domain.GameRepository;
import jeuderole.game.domain.exception.GameNotFoundException;

public class InMemoryGameRepository implements GameRepository {

    private final Map<String, GamePersistenceModel> games = new ConcurrentHashMap<>();
    private final GamePersistenceMapper persistenceMapper;

    public InMemoryGameRepository(GamePersistenceMapper persistenceMapper) {
        this.persistenceMapper = persistenceMapper;
    }

    @Override
    public void save(Game game) {
        GamePersistenceModel model = persistenceMapper.toPersistence(game);
        games.put(model.id(), model);
    }

    @Override
    public Game fetchById(GameId id) {
        GamePersistenceModel model = games.get(id.value());
        if (model == null) {
            throw new GameNotFoundException(id);
        }
        return persistenceMapper.toDomain(model);
    }
}
