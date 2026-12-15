package votreprojet.lobby.lobby.domain.exception;

public sealed class LobbyException extends RuntimeException
        permits ForbiddenLobbyActionException,
        LobbyNotFoundException,
        PlayerNotInLobbyException,
        AlreadyInLobbyException,
        AlreadyMemberException,
        LobbyFullException,
        GameAlreadyStartedException {

    public LobbyException(String message) {
        super(message);
    }
}
