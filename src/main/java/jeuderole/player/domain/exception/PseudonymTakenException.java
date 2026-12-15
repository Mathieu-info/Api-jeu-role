package jeuderole.player.domain.exception;

public final class PseudonymTakenException extends PlayerException {

    public PseudonymTakenException() {
        super("Ce pseudonyme est déjà utilisé.");
    }
}
