package jeuderole.player.infrastructure;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jeuderole.player.domain.PlayerId;
import jeuderole.player.domain.Session;
import jeuderole.player.domain.SessionRepository;
import jeuderole.player.domain.SessionToken;
import jeuderole.player.domain.exception.NotAuthenticatedException;

public class InMemorySessionRepository implements SessionRepository {

    private final Map<String, String> playerIdByToken = new ConcurrentHashMap<>();

    @Override
    public void save(Session session) {
        playerIdByToken.put(session.token().value(), session.playerId().value());
    }

    @Override
    public Session fetchByToken(SessionToken token) {
        String playerId = playerIdByToken.get(token.value());
        if (playerId == null) {
            throw new NotAuthenticatedException();
        }
        return new Session(token, new PlayerId(playerId));
    }
}
