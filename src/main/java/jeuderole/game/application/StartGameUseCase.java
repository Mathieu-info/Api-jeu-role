package jeuderole.game.application;

import jeuderole.game.domain.Game;
import jeuderole.game.domain.GameFactory;
import jeuderole.game.domain.GameRepository;
import jeuderole.game.domain.HeroGateway;
import jeuderole.game.domain.LobbyId;
import jeuderole.game.domain.LobbyStarter;
import jeuderole.game.domain.PlayerId;
import jeuderole.game.domain.StartedLobby;

public class StartGameUseCase {

    private final LobbyStarter lobbyStarter;
    private final GameFactory gameFactory;
    private final GameRepository gameRepository;
    private final HeroGateway heroGateway;
    private final GameOutputMapper outputMapper;

    public StartGameUseCase(
            LobbyStarter lobbyStarter,
            GameFactory gameFactory,
            GameRepository gameRepository,
            HeroGateway heroGateway,
            GameOutputMapper outputMapper) {
        this.lobbyStarter = lobbyStarter;
        this.gameFactory = gameFactory;
        this.gameRepository = gameRepository;
        this.heroGateway = heroGateway;
        this.outputMapper = outputMapper;
    }

    public GameOutput execute(StartGameCommand command) {
        // ÉTAPE P1-3 — le module lobby applique les règles du lancement (hôte, 2 à 4 joueurs, héros choisis).
        StartedLobby started =
                lobbyStarter.start(new LobbyId(command.lobbyId()), new PlayerId(command.playerId()));

        // ÉTAPE P1-4 — la partie est créée avec EXACTEMENT les héros du lobby, puis sauvegardée.
        Game game = gameFactory.create(started.lobbyId(), started.participants());
        gameRepository.save(game);

        // ÉTAPE P1-5 — les héros entrent dans la partie (ils ne peuvent plus être sélectionnés ailleurs).
        heroGateway.enterGame(game.id(), game.heroIds());
        return outputMapper.toOutput(game);
    }
}
