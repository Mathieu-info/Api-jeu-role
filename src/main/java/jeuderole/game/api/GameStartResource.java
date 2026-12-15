package jeuderole.game.api;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import java.net.URI;
import jeuderole.game.application.GameOutput;
import jeuderole.game.application.StartGameCommand;
import jeuderole.game.application.StartGameUseCase;
import jeuderole.shared.api.CurrentPlayer;

@Path("/lobbies/{lobbyId}/game")
@Produces(MediaType.APPLICATION_JSON)
public class GameStartResource {

    private final StartGameUseCase startGameUseCase;
    private final GameResponseMapper responseMapper;

    public GameStartResource(StartGameUseCase startGameUseCase, GameResponseMapper responseMapper) {
        this.startGameUseCase = startGameUseCase;
        this.responseMapper = responseMapper;
    }

    @POST
    public Response startGame(
            @PathParam("lobbyId") String lobbyId, @Context SecurityContext securityContext) {
        GameOutput game =
                startGameUseCase.execute(new StartGameCommand(lobbyId, CurrentPlayer.id(securityContext)));
        return Response.created(URI.create("/games/" + game.id()))
                .entity(responseMapper.toGame(game))
                .build();
    }
}
