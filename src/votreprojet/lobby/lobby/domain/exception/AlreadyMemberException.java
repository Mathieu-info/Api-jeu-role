package votreprojet.lobby.lobby.domain.exception;

import votreprojet.lobby.lobby.domain.LobbyId;

public final class AlreadyMemberException extends LobbyException {
    public AlreadyMemberException(LobbyId lobbyId, String playerId) {
        super("Le joueur " + playerId + " est déjà membre du lobby " + lobbyId.value());
    }
}
