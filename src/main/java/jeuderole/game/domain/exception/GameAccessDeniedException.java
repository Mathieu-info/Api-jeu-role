package jeuderole.game.domain.exception;

public final class GameAccessDeniedException extends GameException {

    public GameAccessDeniedException() {
        super("Seuls les joueurs de la partie peuvent la consulter.");
    }
}
