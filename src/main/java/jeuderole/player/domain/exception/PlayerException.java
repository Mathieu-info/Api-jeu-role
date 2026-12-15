package jeuderole.player.domain.exception;

public abstract sealed class PlayerException extends RuntimeException
        permits InvalidPseudonymException, InvalidEmailException, PasswordTooShortException, PseudonymTakenException, EmailTakenException, InvalidCredentialsException, NotAuthenticatedException, PlayerNotFoundException, PlayerAccessDeniedException {

    protected PlayerException(String message) {
        super(message);
    }
}
