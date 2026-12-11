package votreprojet.lobby.lobby.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import votreprojet.lobby.lobby.domain.exception.AlreadyInLobbyException;
import votreprojet.lobby.lobby.domain.exception.AlreadyMemberException;
import votreprojet.lobby.lobby.domain.exception.ForbiddenLobbyActionException;
import votreprojet.lobby.lobby.domain.exception.GameAlreadyStartedException;
import votreprojet.lobby.lobby.domain.exception.LobbyException;
import votreprojet.lobby.lobby.domain.exception.LobbyFullException;
import votreprojet.lobby.lobby.domain.exception.LobbyNotFoundException;
import votreprojet.lobby.lobby.domain.exception.PlayerNotInLobbyException;

@Provider
public class LobbyExceptionMapper implements ExceptionMapper<LobbyException> {

    @Override
    public Response toResponse(LobbyException exception) {
        ErrorMapping mapping = mapException(exception);

        return Response.status(mapping.status())
                .type(MediaType.APPLICATION_JSON)
                .entity(new ErrorResponse(mapping.errorCode(), exception.getMessage()))
                .build();
    }

    private ErrorMapping mapException(LobbyException exception) {
        return switch (exception) {
            case ForbiddenLobbyActionException ignored ->
                    new ErrorMapping(Response.Status.FORBIDDEN, "FORBIDDEN");

            case LobbyNotFoundException ignored ->
                    new ErrorMapping(Response.Status.NOT_FOUND, "LOBBY_NOT_FOUND");

            case PlayerNotInLobbyException ignored ->
                    new ErrorMapping(Response.Status.NOT_FOUND, "PLAYER_NOT_IN_LOBBY");

            case AlreadyInLobbyException ignored ->
                    new ErrorMapping(Response.Status.CONFLICT, "ALREADY_IN_LOBBY");

            case AlreadyMemberException ignored ->
                    new ErrorMapping(Response.Status.CONFLICT, "ALREADY_MEMBER");

            case LobbyFullException ignored ->
                    new ErrorMapping(Response.Status.CONFLICT, "LOBBY_FULL");

            case GameAlreadyStartedException ignored ->
                    new ErrorMapping(Response.Status.CONFLICT, "GAME_ALREADY_STARTED");

            default ->
                    new ErrorMapping(Response.Status.BAD_REQUEST, "LOBBY_ERROR");
        };
    }

    private record ErrorMapping(Response.Status status, String errorCode) {}

    public record ErrorResponse(String error, String message) {}
}
