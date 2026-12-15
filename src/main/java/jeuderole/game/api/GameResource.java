package jeuderole.game.api;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import jeuderole.game.application.GetGameQuery;
import jeuderole.game.application.GetGameUseCase;
import jeuderole.shared.api.CurrentPlayer;


@Path("/games")
@Produces(MediaType.APPLICATION_JSON)
public class GameResource {

    private final GetGameUseCase getGameUseCase;
    private final GameResponseMapper responseMapper;

    public GameResource(GetGameUseCase getGameUseCase, GameResponseMapper responseMapper) {
        this.getGameUseCase = getGameUseCase;
        this.responseMapper = responseMapper;
    }

    @GET
    @Path("{gameId}")
    public Response getGame(@PathParam("gameId") String gameId, @Context SecurityContext securityContext) {
        return Response.ok(
                        responseMapper.toGame(
                                getGameUseCase.execute(
                                        new GetGameQuery(gameId, CurrentPlayer.id(securityContext)))))
                .build();
    }
}
