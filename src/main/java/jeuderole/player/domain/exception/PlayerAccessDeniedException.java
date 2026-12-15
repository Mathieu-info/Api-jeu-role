package jeuderole.player.domain.exception;


public final class PlayerAccessDeniedException extends PlayerException {

    public PlayerAccessDeniedException() {
        super("Un joueur ne peut consulter que son propre profil.");
    }
}
