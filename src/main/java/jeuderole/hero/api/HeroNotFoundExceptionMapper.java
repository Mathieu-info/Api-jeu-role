package jeuderole.hero.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.hero.domain.exception.HeroNotFoundException;

/** API — ÉTAPE 2-E : héros introuvable -> 404. */
@Provider
public class HeroNotFoundExceptionMapper implements ExceptionMapper<HeroNotFoundException> {


    @Override
    public Response toResponse(HeroNotFoundException exception) {
        return Response.status(Response.Status.NOT_FOUND)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
