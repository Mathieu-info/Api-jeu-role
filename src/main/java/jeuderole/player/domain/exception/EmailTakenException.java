package jeuderole.player.domain.exception;


public final class EmailTakenException extends PlayerException {

    public EmailTakenException() {
        super("Ce courriel est déjà utilisé.");
    }
}
