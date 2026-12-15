package jeuderole.player.domain.exception;

import jeuderole.player.domain.PlayerId;

public final class PlayerNotFoundException extends PlayerException {

    public PlayerNotFoundException(PlayerId id) {
        super("Le joueur " + id.value() + " n'existe pas.");
    }
}
