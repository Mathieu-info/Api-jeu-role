package jeuderole.player.domain.exception;

public final class InvalidCredentialsException extends PlayerException {

    public InvalidCredentialsException() {
        super("Courriel ou mot de passe invalide.");
    }
}
