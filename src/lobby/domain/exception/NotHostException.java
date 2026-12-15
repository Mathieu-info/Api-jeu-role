package jeuderole.lobby.domain.exception;

public final class NotHostException extends LobbyException {

    public NotHostException() {
        super("Seul l'hôte peut lancer la partie.");
    }
}
