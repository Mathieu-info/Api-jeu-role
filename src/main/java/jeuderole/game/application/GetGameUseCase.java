package jeuderole.game.application;

import jeuderole.game.domain.Game;
import jeuderole.game.domain.GameId;
import jeuderole.game.domain.GameRepository;
import jeuderole.game.domain.PlayerId;
import jeuderole.game.domain.exception.GameAccessDeniedException;

public class GetGameUseCase {

    private final GameRepository gameRepository;
    private final GameOutputMapper outputMapper;

    public GetGameUseCase(GameRepository gameRepository, GameOutputMapper outputMapper) {
        this.gameRepository = gameRepository;
        this.outputMapper = outputMapper;
    }

    public GameOutput execute(GetGameQuery query) {
        Game game = gameRepository.fetchById(new GameId(query.gameId()));
        if (!game.hasPlayer(new PlayerId(query.playerId()))) {
            throw new GameAccessDeniedException();
        }
        return outputMapper.toOutput(game);
    }
}
