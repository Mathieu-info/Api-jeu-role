package jeuderole.player.application;

import jeuderole.player.domain.Player;
import jeuderole.player.domain.PlayerId;
import jeuderole.player.domain.PlayerRepository;
import jeuderole.player.domain.exception.PlayerAccessDeniedException;

public class GetPlayerUseCase {

    private final PlayerRepository playerRepository;
    private final PlayerOutputMapper outputMapper;

    public GetPlayerUseCase(PlayerRepository playerRepository, PlayerOutputMapper outputMapper) {
        this.playerRepository = playerRepository;
        this.outputMapper = outputMapper;
    }

    public PlayerOutput execute(GetPlayerQuery query) {
        PlayerId requested = new PlayerId(query.playerId());
        Player player = playerRepository.fetchById(requested);
        if (!player.is(new PlayerId(query.requesterId()))) {
            throw new PlayerAccessDeniedException();
        }
        return outputMapper.toOutput(player);
    }
}
