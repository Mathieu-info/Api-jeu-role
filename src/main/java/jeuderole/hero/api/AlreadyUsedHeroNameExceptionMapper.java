package jeuderole.hero.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jeuderole.hero.domain.exception.AlreadyUsedHeroNameException;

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
