package votreprojet.lobby.lobby.api;

import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import java.net.URI;
import java.util.List;
import votreprojet.lobby.lobby.api.dto.LobbyResponse;
import votreprojet.lobby.lobby.api.dto.LobbySummaryResponse;
import votreprojet.lobby.lobby.application.CreateLobbyUseCase;
import votreprojet.lobby.lobby.application.GetLobbyUseCase;
import votreprojet.lobby.lobby.application.JoinLobbyUseCase;
import votreprojet.lobby.lobby.application.LeaveLobbyUseCase;
import votreprojet.lobby.lobby.application.ListOpenLobbiesUseCase;
import votreprojet.lobby.lobby.application.LobbyOutput;

@Path("/lobbies")
@Produces(MediaType.APPLICATION_JSON)
public class LobbyResource {

    private final CreateLobbyUseCase createUseCase;
    private final ListOpenLobbiesUseCase listUseCase;
    private final GetLobbyUseCase getUseCase;
    private final JoinLobbyUseCase joinUseCase;
    private final LeaveLobbyUseCase leaveUseCase;
    private final LobbyResponseMapper responseMapper;

    public LobbyResource(
            CreateLobbyUseCase createUseCase,
            ListOpenLobbiesUseCase listUseCase,
            GetLobbyUseCase getUseCase,
            JoinLobbyUseCase joinUseCase,
            LeaveLobbyUseCase leaveUseCase,
            LobbyResponseMapper responseMapper) {
        this.createUseCase = createUseCase;
        this.listUseCase = listUseCase;
        this.getUseCase = getUseCase;
        this.joinUseCase = joinUseCase;
        this.leaveUseCase = leaveUseCase;
        this.responseMapper = responseMapper;
    }

    // L1 — Créer un lobby
    @POST
    public Response createLobby(@Context SecurityContext securityContext) {
        String playerId = securityContext.getUserPrincipal().getName();
        String pseudonym = resolvePseudonym(playerId);

        LobbyOutput output = createUseCase.execute(playerId, pseudonym);
        LobbyResponse response = responseMapper.toResponse(output);

        return Response.created(URI.create("/lobbies/" + response.id()))
                .entity(response)
                .build();
    }

    // L2 — Lister les lobbys ouverts avec place disponible
    @GET
    public List<LobbySummaryResponse> listLobbies() {
        return listUseCase.execute().stream()
                .map(responseMapper::toSummaryResponse)
                .toList();
    }

    // L2 — Détail d'un lobby
    @GET
    @Path("/{lobbyId}")
    public LobbyResponse getLobby(@PathParam("lobbyId") String lobbyId) {
        return responseMapper.toResponse(getUseCase.execute(lobbyId));
    }

    // L3 — Rejoindre un lobby
    @POST
    @Path("/{lobbyId}/players")
    public Response joinLobby(
            @PathParam("lobbyId") String lobbyId,
            @Context SecurityContext securityContext) {
        String playerId = securityContext.getUserPrincipal().getName();
        String pseudonym = resolvePseudonym(playerId);

        LobbyOutput output = joinUseCase.execute(lobbyId, playerId, pseudonym);
        LobbyResponse response = responseMapper.toResponse(output);

        return Response.created(URI.create("/lobbies/" + lobbyId + "/players/" + playerId))
                .entity(response)
                .build();
    }

    // L4 — Quitter un lobby
    @DELETE
    @Path("/{lobbyId}/players/{playerId}")
    public Response leaveLobby(
            @PathParam("lobbyId") String lobbyId,
            @PathParam("playerId") String targetPlayerId,
            @Context SecurityContext securityContext) {
        String requesterId = securityContext.getUserPrincipal().getName();
        leaveUseCase.execute(lobbyId, requesterId, targetPlayerId);
        return Response.noContent().build();
    }

    private String resolvePseudonym(String playerId) {
        return "Joueur-" + playerId;
    }
}
