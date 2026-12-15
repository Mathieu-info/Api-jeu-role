package jeuderole.player.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.player.domain.exception.*;
import jeuderole.shared.api.ErrorResponses;


@Provider
public class PlayerExceptionMapper implements ExceptionMapper<PlayerException> {

    @Override
    public Response toResponse(PlayerException exception) {
        return switch (exception) {
            case InvalidPseudonymException e -> error(400, "INVALID_REQUEST", e);
            case InvalidEmailException e -> error(400, "INVALID_REQUEST", e);
            case NotAuthenticatedException e -> error(401, "NOT_AUTHENTICATED", e);
            case InvalidCredentialsException e -> error(401, "INVALID_CREDENTIALS", e);
            case PlayerAccessDeniedException e -> error(403, "FORBIDDEN", e);
            case PlayerNotFoundException e -> error(404, "PLAYER_NOT_FOUND", e);
            case PseudonymTakenException e -> error(409, "PSEUDONYM_TAKEN", e);
            case EmailTakenException e -> error(409, "EMAIL_TAKEN", e);
            case PasswordTooShortException e -> error(422, "PASSWORD_TOO_SHORT", e);
        };
    }

    private Response error(int status, String code, PlayerException exception) {
        return ErrorResponses.of(status, code, exception.getMessage());
    }
}
