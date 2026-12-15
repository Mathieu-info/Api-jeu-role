package votreprojet.lobby.lobby.domain.exception;

public final class ForbiddenLobbyActionException extends LobbyException {
    public ForbiddenLobbyActionException(String message) {
        super(message);
    }
}
