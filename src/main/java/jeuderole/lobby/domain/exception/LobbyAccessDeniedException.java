package jeuderole.lobby.domain.exception;

public final class LobbyAccessDeniedException extends LobbyException {

    public LobbyAccessDeniedException() {
        super("Un joueur n'agit que pour lui-même dans un lobby.");
    }
}
