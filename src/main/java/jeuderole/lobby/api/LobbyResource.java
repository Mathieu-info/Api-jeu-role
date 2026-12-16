package jeuderole.lobby.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jeuderole.lobby.api.dto.LobbySummaryResponse;
import jeuderole.lobby.api.dto.SelectHeroRequest;
import jeuderole.lobby.application.*;
import jeuderole.shared.api.CurrentPlayer;

import java.net.URI;


@Path("/lobbies")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LobbyResource {

    private final CreateLobbyUseCase createLobbyUseCase;
    private final ListLobbiesUseCase listLobbiesUseCase;
    private final GetLobbyUseCase getLobbyUseCase;
    private final JoinLobbyUseCase joinLobbyUseCase;
    private final LeaveLobbyUseCase leaveLobbyUseCase;
    private final SelectHeroUseCase selectHeroUseCase;
    private final LobbyResponseMapper responseMapper;

    public LobbyResource(
            CreateLobbyUseCase createLobbyUseCase,
            ListLobbiesUseCase listLobbiesUseCase,
            GetLobbyUseCase getLobbyUseCase,
            JoinLobbyUseCase joinLobbyUseCase,
            LeaveLobbyUseCase leaveLobbyUseCase,
            SelectHeroUseCase selectHeroUseCase,
            LobbyResponseMapper responseMapper) {
        this.createLobbyUseCase = createLobbyUseCase;
        this.listLobbiesUseCase = listLobbiesUseCase;
        this.getLobbyUseCase = getLobbyUseCase;
        this.joinLobbyUseCase = joinLobbyUseCase;
        this.leaveLobbyUseCase = leaveLobbyUseCase;
        this.selectHeroUseCase = selectHeroUseCase;
        this.responseMapper = responseMapper;
    }

    @POST
    public Response createLobby(@Context SecurityContext securityContext, @Context UriInfo uriInfo) {
        LobbyOutput lobby =
                createLobbyUseCase.execute(new CreateLobbyCommand(CurrentPlayer.id(securityContext)));
        URI location = uriInfo.getAbsolutePathBuilder().path(lobby.id()).build();
        return Response.created(location).entity(responseMapper.toResponse(lobby)).build();
    }

    @GET
    public Response listLobbies() {
        java.util.List<LobbySummaryResponse> lobbies =
                listLobbiesUseCase.execute().stream().map(responseMapper::toSummary).toList();
        return Response.ok(lobbies).build();
    }

    @GET
    @Path("{lobbyId}")
    public Response getLobby(@PathParam("lobbyId") String lobbyId) {
        return Response.ok(responseMapper.toResponse(getLobbyUseCase.execute(new GetLobbyQuery(lobbyId))))
                .build();
    }

    @POST
    @Path("{lobbyId}/players")
    public Response joinLobby(
            @PathParam("lobbyId") String lobbyId,
            @Context SecurityContext securityContext,
            @Context UriInfo uriInfo) {
        String playerId = CurrentPlayer.id(securityContext);
        LobbyOutput lobby = joinLobbyUseCase.execute(new JoinLobbyCommand(lobbyId, playerId));
        URI location = uriInfo.getAbsolutePathBuilder().path(playerId).build();
        return Response.created(location).entity(responseMapper.toResponse(lobby)).build();
    }

    @DELETE
    @Path("{lobbyId}/players/{playerId}")
    public Response leaveLobby(
            @PathParam("lobbyId") String lobbyId,
            @PathParam("playerId") String playerId,
            @Context SecurityContext securityContext) {
        leaveLobbyUseCase.execute(
                new LeaveLobbyCommand(lobbyId, playerId, CurrentPlayer.id(securityContext)));
        return Response.noContent().build();
    }

    @PUT
    @Path("{lobbyId}/players/{playerId}/hero")
    public Response selectHero(
            @PathParam("lobbyId") String lobbyId,
            @PathParam("playerId") String playerId,
            @NotNull @Valid SelectHeroRequest request,
            @Context SecurityContext securityContext) {
        LobbyOutput lobby =
                selectHeroUseCase.execute(
                        new SelectHeroCommand(
                                lobbyId, playerId, CurrentPlayer.id(securityContext), request.heroId()));
        return Response.ok(responseMapper.toResponse(lobby)).build();
    }
}
