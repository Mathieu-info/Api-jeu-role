package jeuderole.hero.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.hero.domain.exception.HeroException;

@Provider
public class HeroExceptionMapper implements ExceptionMapper<HeroException> {

    private static final int UNPROCESSABLE_CONTENT = 422;

    @Override
    public Response toResponse(HeroException exception) {
        return Response.status(UNPROCESSABLE_CONTENT)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
