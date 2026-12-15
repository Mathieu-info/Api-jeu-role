package jeuderole.game.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import jeuderole.game.api.dto.AttackRequest;
import jeuderole.game.application.AttackCommand;
import jeuderole.game.application.AttackUseCase;
import jeuderole.shared.api.CurrentPlayer;

@Path("/heroes/{heroId}/attacks")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AttackResource {

    private final AttackUseCase attackUseCase;
    private final GameResponseMapper responseMapper;

    public AttackResource(AttackUseCase attackUseCase, GameResponseMapper responseMapper) {
        this.attackUseCase = attackUseCase;
        this.responseMapper = responseMapper;
    }

    @POST
    public Response attack(
            @PathParam("heroId") String heroId,
            @NotNull @Valid AttackRequest request,
            @Context SecurityContext securityContext) {
        var attack =
                attackUseCase.execute(
                        new AttackCommand(CurrentPlayer.id(securityContext), heroId, request.targetHeroId()));
        return Response.ok(responseMapper.toAttack(attack)).build();
    }
}
