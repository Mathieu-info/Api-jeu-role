package jeuderole.hero.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.hero.domain.exception.HeroException;

/** API — ÉTAPE 1-E : règle d'affaires brisée -> 422 (valeur par défaut pour toutes les HeroException ; Jersey choisit le mapper le plus spécifique). */
@Provider
public class HeroExceptionMapper implements ExceptionMapper<HeroException> {

    // Jakarta REST n'a pas de constante pour 422 : on la nomme nous-mêmes.
    private static final int UNPROCESSABLE_CONTENT = 422;

    @Override
    public Response toResponse(HeroException exception) {
        return Response.status(UNPROCESSABLE_CONTENT)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
