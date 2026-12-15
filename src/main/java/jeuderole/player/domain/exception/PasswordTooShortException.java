package jeuderole.player.domain.exception;

public final class PasswordTooShortException extends PlayerException {

    public PasswordTooShortException(int minimum) {
        super("Le mot de passe doit contenir au moins " + minimum + " caractères.");
    }
}
