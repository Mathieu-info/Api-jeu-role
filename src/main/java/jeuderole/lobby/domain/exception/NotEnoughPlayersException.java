package jeuderole.lobby.domain.exception;

public final class NotEnoughPlayersException extends LobbyException {

    public NotEnoughPlayersException(int minimum) {
        super("Il faut au moins " + minimum + " joueurs pour lancer la partie.");
    }
}
