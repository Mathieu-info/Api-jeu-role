package jeuderole.game.domain.exception;

import jeuderole.game.domain.GameId;

/** DOMAINE — règle brisée : GameNotFoundException. */
public final class GameNotFoundException extends GameException {

    public GameNotFoundException(GameId id) {
        super("La partie " + id.value() + " n'existe pas.");
    }
}
