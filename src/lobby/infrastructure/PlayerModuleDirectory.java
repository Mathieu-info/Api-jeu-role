package jeuderole.lobby.infrastructure;

import jeuderole.lobby.domain.PlayerDirectory;
import jeuderole.lobby.domain.PlayerId;
import jeuderole.player.application.GetPseudonymUseCase;

public class PlayerModuleDirectory implements PlayerDirectory {

    private final GetPseudonymUseCase getPseudonymUseCase;

    public PlayerModuleDirectory(GetPseudonymUseCase getPseudonymUseCase) {
        this.getPseudonymUseCase = getPseudonymUseCase;
    }

    @Override
    public String pseudonymOf(PlayerId playerId) {
        return getPseudonymUseCase.execute(playerId.value());
    }
}
