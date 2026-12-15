package jeuderole.lobby.domain.exception;

import jeuderole.lobby.domain.LobbyId;

public final class LobbyNotFoundException extends LobbyException {

    public LobbyNotFoundException(LobbyId id) {
        super("Le lobby " + id.value() + " n'existe pas.");
    }
}
