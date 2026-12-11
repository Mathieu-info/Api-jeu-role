package votreprojet.lobby.lobby.domain.exception;

import votreprojet.lobby.lobby.domain.LobbyId;

public final class LobbyNotFoundException extends LobbyException {
    public LobbyNotFoundException(LobbyId id) {
        super("Lobby introuvable : " + id.value());
    }
}
