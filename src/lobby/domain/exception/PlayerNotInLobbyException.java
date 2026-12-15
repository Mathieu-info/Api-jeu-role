package jeuderole.lobby.domain.exception;

public final class PlayerNotInLobbyException extends LobbyException {

    public PlayerNotInLobbyException() {
        super("Ce joueur n'est pas membre de ce lobby.");
    }
}
