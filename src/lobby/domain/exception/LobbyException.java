package jeuderole.lobby.domain.exception;


public abstract sealed class LobbyException extends RuntimeException
        permits AlreadyInLobbyException, LobbyNotFoundException, LobbyFullException, AlreadyMemberException, GameAlreadyStartedException, PlayerNotInLobbyException, LobbyAccessDeniedException, HeroInGameException, NotHostException, NotEnoughPlayersException, PlayersNotReadyException {

    protected LobbyException(String message) {
        super(message);
    }
}
