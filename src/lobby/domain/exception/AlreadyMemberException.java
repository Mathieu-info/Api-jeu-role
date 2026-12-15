package jeuderole.lobby.domain.exception;

public final class AlreadyMemberException extends LobbyException {

    public AlreadyMemberException() {
        super("Le joueur est déjà membre de ce lobby.");
    }
}
