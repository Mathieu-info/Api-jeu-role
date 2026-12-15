package jeuderole.game.domain;

import java.util.List;
import java.util.Set;

public class GameFactory {

    public Game create(LobbyId lobbyId, List<Participant> participants) {
        return new Game(GameId.generate(), lobbyId, participants, Set.of(), GameState.IN_PROGRESS, null);
    }
}
