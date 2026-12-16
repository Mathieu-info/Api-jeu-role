package jeuderole.lobby.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.lobby.domain.exception.*;
import jeuderole.shared.api.ErrorResponses;

@Provider
public class LobbyExceptionMapper implements ExceptionMapper<LobbyException> {

    @Override
    public Response toResponse(LobbyException exception) {
        return switch (exception) {
            case LobbyAccessDeniedException e -> error(403, "FORBIDDEN", e);
            case NotHostException e -> error(403, "NOT_HOST", e);
            case LobbyNotFoundException e -> error(404, "LOBBY_NOT_FOUND", e);
            case PlayerNotInLobbyException e -> error(404, "PLAYER_NOT_IN_LOBBY", e);
            case AlreadyInLobbyException e -> error(409, "ALREADY_IN_LOBBY", e);
            case AlreadyMemberException e -> error(409, "ALREADY_MEMBER", e);
            case LobbyFullException e -> error(409, "LOBBY_FULL", e);
            case GameAlreadyStartedException e -> error(409, "GAME_ALREADY_STARTED", e);
            case HeroInGameException e -> error(409, "HERO_IN_GAME", e);
            case NotEnoughPlayersException e -> error(409, "NOT_ENOUGH_PLAYERS", e);
            case PlayersNotReadyException e -> error(409, "PLAYERS_NOT_READY", e);
        };
    }

    private Response error(int status, String code, LobbyException exception) {
        return ErrorResponses.of(status, code, exception.getMessage());
    }
}
