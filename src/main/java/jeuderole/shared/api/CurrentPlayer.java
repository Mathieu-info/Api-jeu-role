package jeuderole.shared.api;

import jakarta.ws.rs.core.SecurityContext;

public final class CurrentPlayer {

    private CurrentPlayer() {}

    public static String id(SecurityContext securityContext) {
        return securityContext.getUserPrincipal().getName();
    }
}
