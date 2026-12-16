package jeuderole.lobby.domain.exception;

public final class HeroInGameException extends LobbyException {

    public HeroInGameException() {
        super("Ce héros est déjà engagé dans une partie en cours.");
    }
}
