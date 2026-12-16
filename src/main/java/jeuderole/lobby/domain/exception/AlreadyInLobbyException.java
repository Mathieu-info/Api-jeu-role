package jeuderole.lobby.domain.exception;

public final class AlreadyInLobbyException extends LobbyException {

    public AlreadyInLobbyException() {
        super("Le joueur est déjà membre d'un lobby ouvert.");
    }
}
