package jeuderole.player.api;

import jeuderole.player.api.dto.PlayerResponse;
import jeuderole.player.application.PlayerOutput;


public class PlayerResponseMapper {

    public PlayerResponse toResponse(PlayerOutput player) {
        return new PlayerResponse(player.id(), player.pseudonym(), player.email());
    }
}
