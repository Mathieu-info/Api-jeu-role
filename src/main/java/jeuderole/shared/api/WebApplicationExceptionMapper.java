package jeuderole.shared.api;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class WebApplicationExceptionMapper implements ExceptionMapper<WebApplicationException> {

    @Override
    public Response toResponse(WebApplicationException exception) {
        int status = exception.getResponse().getStatus();
        String code = status == 400 ? "INVALID_REQUEST" : "HTTP_" + status;
        return ErrorResponses.of(status, code, "La requête ne peut pas être traitée (HTTP " + status + ").");
    }
}
