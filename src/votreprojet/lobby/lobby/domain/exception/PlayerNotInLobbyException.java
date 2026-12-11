package votreprojet.lobby.lobby.domain.exception;

import votreprojet.lobby.lobby.domain.LobbyId;

public final class PlayerNotInLobbyException extends LobbyException {
    public PlayerNotInLobbyException(LobbyId lobbyId, String playerId) {
        super("Le joueur " + playerId + " n'est pas membre du lobby " + lobbyId.value());
    }
}
