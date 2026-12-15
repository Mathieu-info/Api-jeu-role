package jeuderole.hero.domain.exception;

public class InvalidPlayerIdException extends HeroException {

    public InvalidPlayerIdException() {
        super("Player id cannot be blank.");
    }
}
