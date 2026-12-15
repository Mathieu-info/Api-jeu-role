package jeuderole.game;

import jeuderole.game.api.AttackResource;
import jeuderole.game.api.GameExceptionMapper;
import jeuderole.game.api.GameResource;
import jeuderole.game.api.GameResponseMapper;
import jeuderole.game.api.GameStartResource;
import jeuderole.game.application.AttackUseCase;
import jeuderole.game.application.GameOutputMapper;
import jeuderole.game.application.GetGameUseCase;
import jeuderole.game.application.StartGameUseCase;
import jeuderole.game.domain.GameFactory;
import jeuderole.game.domain.GameRepository;
import jeuderole.game.domain.HeroGateway;
import jeuderole.game.domain.LobbyStarter;
import jeuderole.game.infrastructure.GamePersistenceMapper;
import jeuderole.game.infrastructure.HeroModuleGateway;
import jeuderole.game.infrastructure.InMemoryGameRepository;
import jeuderole.game.infrastructure.LobbyModuleStarter;
import jeuderole.hero.HeroInstaller;
import jeuderole.lobby.LobbyInstaller;
import org.glassfish.jersey.server.ResourceConfig;

public class GameInstaller {

    private final GameRepository gameRepository = new InMemoryGameRepository(new GamePersistenceMapper());
    private final LobbyStarter lobbyStarter;
    private final HeroGateway heroGateway;

    public GameInstaller(LobbyInstaller lobbyInstaller, HeroInstaller heroInstaller) {
        this.lobbyStarter = new LobbyModuleStarter(lobbyInstaller.startLobbyUseCase());
        this.heroGateway =
                new HeroModuleGateway(
                        heroInstaller.assignHeroesToGameUseCase(),
                        heroInstaller.releaseHeroesFromGameUseCase(),
                        heroInstaller.attackHeroUseCase(),
                        heroInstaller.getHeroesPublicUseCase());
    }

    public void install(ResourceConfig resourceConfig) {
        GameOutputMapper outputMapper = new GameOutputMapper(heroGateway);
        GameResponseMapper responseMapper = new GameResponseMapper();
        resourceConfig.register(
                new GameStartResource(
                        new StartGameUseCase(
                                lobbyStarter, new GameFactory(), gameRepository, heroGateway, outputMapper),
                        responseMapper));
        resourceConfig.register(
                new GameResource(new GetGameUseCase(gameRepository, outputMapper), responseMapper));
        resourceConfig.register(
                new AttackResource(new AttackUseCase(heroGateway, gameRepository), responseMapper));
        resourceConfig.register(new GameExceptionMapper());
    }
}
