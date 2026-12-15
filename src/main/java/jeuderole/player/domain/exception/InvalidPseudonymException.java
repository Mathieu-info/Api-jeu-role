package jeuderole.player.domain.exception;


public final class InvalidPseudonymException extends PlayerException {

    public InvalidPseudonymException() {
        super("Le pseudonyme doit contenir de 3 à 20 caractères : lettres, chiffres ou tiret bas.");
    }
}
