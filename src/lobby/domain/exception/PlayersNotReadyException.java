package jeuderole.lobby.domain.exception;

public final class PlayersNotReadyException extends LobbyException {

    public PlayersNotReadyException() {
        super("Chaque membre doit avoir sélectionné un héros avant le lancement.");
    }
}
