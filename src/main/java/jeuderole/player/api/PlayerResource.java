package jeuderole.player.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import jakarta.ws.rs.core.UriInfo;
import java.net.URI;
import jeuderole.player.api.dto.CreatePlayerRequest;
import jeuderole.player.api.dto.PlayerResponse;
import jeuderole.player.application.CreatePlayerUseCase;
import jeuderole.player.application.GetPlayerQuery;
import jeuderole.player.application.GetPlayerUseCase;
import jeuderole.player.application.PlayerOutput;
import jeuderole.shared.api.CurrentPlayer;

@Path("/players")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PlayerResource {

    private final CreatePlayerUseCase createPlayerUseCase;
    private final GetPlayerUseCase getPlayerUseCase;
    private final PlayerResponseMapper responseMapper;

    public PlayerResource(
            CreatePlayerUseCase createPlayerUseCase,
            GetPlayerUseCase getPlayerUseCase,
            PlayerResponseMapper responseMapper) {
        this.createPlayerUseCase = createPlayerUseCase;
        this.getPlayerUseCase = getPlayerUseCase;
        this.responseMapper = responseMapper;
    }

    @POST
    public Response createPlayer(@NotNull @Valid CreatePlayerRequest request, @Context UriInfo uriInfo) {
        PlayerOutput player =
                createPlayerUseCase.execute(
                        new jeuderole.player.application.CreatePlayerCommand(
                                request.pseudonym(), request.email(), request.password()));
        URI location = uriInfo.getAbsolutePathBuilder().path(player.id()).build();
        return Response.created(location).entity(responseMapper.toResponse(player)).build();
    }

    @GET
    @Path("{playerId}")
    public Response getPlayer(
            @PathParam("playerId") String playerId, @Context SecurityContext securityContext) {
        PlayerOutput player =
                getPlayerUseCase.execute(
                        new GetPlayerQuery(playerId, CurrentPlayer.id(securityContext)));
        return Response.ok(responseMapper.toResponse(player)).build();
    }
}
