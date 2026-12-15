package jeuderole.lobby.domain.exception;

public final class LobbyFullException extends LobbyException {

    public LobbyFullException(int maxPlayers) {
        super("Le lobby est plein (" + maxPlayers + " joueurs).");
    }
}
