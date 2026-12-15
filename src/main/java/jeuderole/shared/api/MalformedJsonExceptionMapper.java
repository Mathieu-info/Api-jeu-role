package jeuderole.shared.api;

import jakarta.json.bind.JsonbException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/** API — JSON illisible ou de mauvais type -> 400 INVALID_REQUEST. */
@Provider
public class MalformedJsonExceptionMapper implements ExceptionMapper<JsonbException> {

    @Override
    public Response toResponse(JsonbException exception) {
        return ErrorResponses.of(400, "INVALID_REQUEST", "Le corps de la requête est illisible.");
    }
}
