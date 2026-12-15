package jeuderole.player.application;

import jeuderole.player.domain.Player;


public class PlayerOutputMapper {

    public PlayerOutput toOutput(Player player) {
        return new PlayerOutput(
                player.id().value(), player.pseudonym().value(), player.email().value());
    }
}
