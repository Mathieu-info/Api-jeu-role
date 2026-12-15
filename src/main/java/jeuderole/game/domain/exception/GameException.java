package jeuderole.game.domain.exception;


public abstract sealed class GameException extends RuntimeException
        permits GameNotFoundException, GameAccessDeniedException {

    protected GameException(String message) {
        super(message);
    }
}
