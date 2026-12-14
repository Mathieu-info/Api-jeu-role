package jeuderole.hero.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import java.net.URI;
import jeuderole.hero.api.dto.CreateHeroRequest;
import jeuderole.hero.application.CreateHeroCommand;
import jeuderole.hero.application.CreateHeroUseCase;
import jeuderole.hero.application.GetHeroQuery;
import jeuderole.hero.application.GetHeroUseCase;
import jeuderole.hero.application.HeroOutput;

@Path("/heroes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class HeroResource {

    private final CreateHeroUseCase createHeroUseCase;
    private final CreateHeroRequestMapper requestMapper;
    private final GetHeroUseCase getHeroUseCase;
    private final HeroResponseMapper responseMapper;

    public HeroResource(
            CreateHeroUseCase createHeroUseCase,
            CreateHeroRequestMapper requestMapper,
            GetHeroUseCase getHeroUseCase,
            HeroResponseMapper responseMapper) {
        this.createHeroUseCase = createHeroUseCase;
        this.requestMapper = requestMapper;
        this.getHeroUseCase = getHeroUseCase;
        this.responseMapper = responseMapper;
    }
    @POST
    public Response createHero(
            @HeaderParam("Player") @NotNull String playerId,
            @NotNull @Valid CreateHeroRequest request,
            @Context UriInfo uriInfo) {

        CreateHeroCommand command = requestMapper.toCommand(playerId, request);

        HeroOutput hero = createHeroUseCase.execute(command);

        URI location = uriInfo.getAbsolutePathBuilder().path(hero.id()).build();
        return Response.created(location).build();
    }

    @GET
    @Path("{id}")
    public Response getHero(
            @HeaderParam("Player") @NotNull String playerId, @PathParam("id") String heroId) {

        HeroOutput hero = getHeroUseCase.execute(new GetHeroQuery(heroId, playerId));

        return Response.ok(responseMapper.toResponse(hero)).build();
    }
}
