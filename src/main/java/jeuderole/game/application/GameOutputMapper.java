package jeuderole.game.application;

import java.util.List;
import jeuderole.game.domain.Game;
import jeuderole.game.domain.HeroGateway;
import jeuderole.game.domain.HeroId;
import jeuderole.game.domain.HeroView;

public class GameOutputMapper {

    private final HeroGateway heroGateway;

    public GameOutputMapper(HeroGateway heroGateway) {
        this.heroGateway = heroGateway;
    }

    public GameOutput toOutput(Game game) {
        List<GameOutput.HeroOutput> heroes =
                heroGateway.viewsOf(game.heroIds()).stream().map(this::hero).toList();
        return new GameOutput(
                game.id().value(),
                game.lobbyId().value(),
                Game.MODE,
                game.state().name(),
                game.winner().map(HeroId::value).orElse(null),
                heroes);
    }

    private GameOutput.HeroOutput hero(HeroView hero) {
        return new GameOutput.HeroOutput(
                hero.id().value(),
                hero.name(),
                hero.playerId().value(),
                hero.level(),
                hero.currentHitPoints(),
                hero.maxHitPoints());
    }
}
