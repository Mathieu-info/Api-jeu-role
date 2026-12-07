package jeuderole.hero.domain.exception;

/** DOMAINE — règle brisée : un héros appartient à un joueur identifié. */
public class InvalidPlayerIdException extends HeroException {

    public InvalidPlayerIdException() {
        super("Player id cannot be blank.");
    }
}
