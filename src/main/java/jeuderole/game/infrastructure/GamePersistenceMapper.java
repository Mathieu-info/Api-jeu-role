package jeuderole.game.infrastructure;

import java.util.HashSet;
import java.util.List;
import jeuderole.game.domain.Game;
import jeuderole.game.domain.GameId;
import jeuderole.game.domain.GameState;
import jeuderole.game.domain.HeroId;
import jeuderole.game.domain.LobbyId;
import jeuderole.game.domain.Participant;
import jeuderole.game.domain.PlayerId;

public class GamePersistenceMapper {

    public GamePersistenceModel toPersistence(Game game) {
        return new GamePersistenceModel(
                game.id().value(),
                game.lobbyId().value(),
                game.participants().stream()
                        .map(
                                p ->
                                        new GamePersistenceModel.ParticipantModel(
                                                p.heroId().value(), p.playerId().value()))
                        .toList(),
                game.defeated().stream().map(HeroId::value).toList(),
                game.state().name(),
                game.winner().map(HeroId::value).orElse(null));
    }

    public Game toDomain(GamePersistenceModel model) {
        List<Participant> participants =
                model.participants().stream()
                        .map(p -> new Participant(new HeroId(p.heroId()), new PlayerId(p.playerId())))
                        .toList();
        return new Game(
                new GameId(model.id()),
                new LobbyId(model.lobbyId()),
                participants,
                new HashSet<>(model.defeatedHeroIds().stream().map(HeroId::new).toList()),
                GameState.valueOf(model.state()),
                model.winnerHeroId() == null ? null : new HeroId(model.winnerHeroId()));
    }
}
