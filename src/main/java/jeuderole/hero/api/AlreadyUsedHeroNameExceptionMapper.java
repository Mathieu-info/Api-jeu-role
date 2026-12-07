package jeuderole.hero.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.hero.domain.exception.AlreadyUsedHeroNameException;

/** API — ÉTAPE 1-E : nom déjà pris -> 409 Conflict (le nom est valide, mais en conflit avec un héros existant). */
@Provider
public class AlreadyUsedHeroNameExceptionMapper implements ExceptionMapper<AlreadyUsedHeroNameException> {


    @Override
    public Response toResponse(AlreadyUsedHeroNameException exception) {
        return Response.status(Response.Status.CONFLICT)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
