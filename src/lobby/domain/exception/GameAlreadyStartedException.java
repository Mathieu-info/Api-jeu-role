package jeuderole.lobby.domain.exception;

public final class GameAlreadyStartedException extends LobbyException {

    public GameAlreadyStartedException() {
        super("La partie de ce lobby est déjà lancée.");
    }
}
