package jeuderole.hero.domain.exception;

public abstract class HeroException extends RuntimeException {

    protected HeroException(String message) {
        super(message);
    }
}
