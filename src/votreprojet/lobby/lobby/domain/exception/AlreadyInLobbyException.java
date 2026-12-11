package votreprojet.lobby.lobby.domain.exception;

public final class AlreadyInLobbyException extends LobbyException {
    public AlreadyInLobbyException(String playerId) {
        super("Le joueur " + playerId + " est déjà membre d'un lobby ouvert.");
    }
}
