package votreprojet.lobby.lobby.domain.exception;

import votreprojet.lobby.lobby.domain.LobbyId;

public final class GameAlreadyStartedException extends LobbyException {
    public GameAlreadyStartedException(LobbyId lobbyId) {
        super("La partie du lobby " + lobbyId.value() + " est déjà lancée.");
    }
}
