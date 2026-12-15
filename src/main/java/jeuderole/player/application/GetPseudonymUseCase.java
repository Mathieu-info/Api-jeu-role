package jeuderole.player.application;

import jeuderole.player.domain.PlayerId;
import jeuderole.player.domain.PlayerRepository;

public class GetPseudonymUseCase {

    private final PlayerRepository playerRepository;

    public GetPseudonymUseCase(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public String execute(String playerId) {
        return playerRepository.fetchById(new PlayerId(playerId)).pseudonym().value();
    }
}
