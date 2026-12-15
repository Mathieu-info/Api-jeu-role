package jeuderole.player.domain.exception;


public final class NotAuthenticatedException extends PlayerException {

    public NotAuthenticatedException() {
        super("Authentification requise : jeton absent ou invalide.");
    }
}
