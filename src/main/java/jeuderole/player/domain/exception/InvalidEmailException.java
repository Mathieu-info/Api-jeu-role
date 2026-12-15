package jeuderole.player.domain.exception;


public final class InvalidEmailException extends PlayerException {

    public InvalidEmailException() {
        super("Le courriel n'est pas une adresse valide.");
    }
}
