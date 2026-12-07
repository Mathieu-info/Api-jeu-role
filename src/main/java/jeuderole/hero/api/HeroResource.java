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

/**
 * API (adaptateur HTTP) — la porte d'entrée. Une ressource reste MINCE : traduire, appeler le use
 * case, construire la réponse. Aucune règle d'affaires ici.
 *
 * <ul>
 *   <li>Cas 1 = créer un héros (POST /heroes) : ÉTAPE 1-1, 1-2...
 *   <li>Cas 2 = consulter un héros (GET /heroes/{id}) : ÉTAPE 2-1, 2-2...
 *   <li>La lettre E désigne une erreur : 1-E, 2-E.
 * </ul>
 */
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

    /**
     * ÉTAPE 1-1 — Jersey reçoit "POST /heroes". Avant cette méthode, Jersey a déjà validé le
     * SCHÉMA (en-tête Player et champs obligatoires présents) : sinon, 400 et on n'arrive jamais ici.
     */
    @POST
    public Response createHero(
            @HeaderParam("Player") @NotNull String playerId,
            @NotNull @Valid CreateHeroRequest request,
            @Context UriInfo uriInfo) {

        // ÉTAPE 1-2 — DTO -> commande.
        CreateHeroCommand command = requestMapper.toCommand(playerId, request);

        // ÉTAPE 1-3 — on confie le travail au use case.
        HeroOutput hero = createHeroUseCase.execute(command);

        // ÉTAPE 1-7 — "201 Created" + en-tête Location.
        URI location = uriInfo.getAbsolutePathBuilder().path(hero.id()).build();
        return Response.created(location).build();
    }

    /** ÉTAPE 2-1 — Jersey reçoit "GET /heroes/{id}" ; en-tête Player absent -> 400. */
    @GET
    @Path("{id}")
    public Response getHero(
            @HeaderParam("Player") @NotNull String playerId, @PathParam("id") String heroId) {

        // ÉTAPE 2-2 — query (deux String : pas de mapper nécessaire) puis use case.
        HeroOutput hero = getHeroUseCase.execute(new GetHeroQuery(heroId, playerId));

        // ÉTAPE 2-6 — sortie -> JSON, "200 OK".
        return Response.ok(responseMapper.toResponse(hero)).build();
    }
}
