package jeuderole.game.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.game.domain.exception.GameAccessDeniedException;
import jeuderole.game.domain.exception.GameException;
import jeuderole.game.domain.exception.GameNotFoundException;
import jeuderole.shared.api.ErrorResponses;

/** API — traduit les règles brisées de la partie en HTTP (switch exhaustif). */
@Provider
public class GameExceptionMapper implements ExceptionMapper<GameException> {

    @Override
    public Response toResponse(GameException exception) {
        return switch (exception) {
            case GameAccessDeniedException e -> ErrorResponses.of(403, "FORBIDDEN", e.getMessage());
            case GameNotFoundException e -> ErrorResponses.of(404, "GAME_NOT_FOUND", e.getMessage());
        };
    }
}
