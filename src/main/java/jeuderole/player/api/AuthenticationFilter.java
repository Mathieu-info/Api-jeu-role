package jeuderole.player.api;

import jakarta.annotation.Priority;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.ext.Provider;
import jeuderole.player.application.AuthenticateUseCase;
import jeuderole.player.domain.exception.NotAuthenticatedException;
import jeuderole.shared.api.ErrorResponses;

@Provider
@Priority(Priorities.AUTHENTICATION)
public class AuthenticationFilter implements ContainerRequestFilter {

    private static final String BEARER_PREFIX = "Bearer ";

    private final AuthenticateUseCase authenticateUseCase;

    public AuthenticationFilter(AuthenticateUseCase authenticateUseCase) {
        this.authenticateUseCase = authenticateUseCase;
    }

    @Override
    public void filter(ContainerRequestContext request) {
        if (isPublicRoute(request)) {
            return;
        }
        try {
            String playerId = authenticateUseCase.execute(bearerToken(request));
            request.setSecurityContext(
                    new PlayerSecurityContext(playerId, request.getSecurityContext().isSecure()));
        } catch (NotAuthenticatedException exception) {
            request.abortWith(ErrorResponses.of(401, "NOT_AUTHENTICATED", exception.getMessage()));
        }
    }

    private boolean isPublicRoute(ContainerRequestContext request) {
        String path = request.getUriInfo().getPath().replaceAll("^/+|/+$", "");
        return request.getMethod().equals("POST") && (path.equals("players") || path.equals("sessions"));
    }

    private String bearerToken(ContainerRequestContext request) {
        String header = request.getHeaderString(HttpHeaders.AUTHORIZATION);
        return header != null && header.startsWith(BEARER_PREFIX)
                ? header.substring(BEARER_PREFIX.length()).trim()
                : null;
    }
}
