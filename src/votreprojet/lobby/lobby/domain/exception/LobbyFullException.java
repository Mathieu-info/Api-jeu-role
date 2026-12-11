package votreprojet.lobby.lobby.domain.exception;

import votreprojet.lobby.lobby.domain.LobbyId;

public final class LobbyFullException extends LobbyException {
    public LobbyFullException(LobbyId lobbyId) {
        super("Le lobby " + lobbyId.value() + " est plein (maximum 4 joueurs).");
    }
}
