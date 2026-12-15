package jeuderole.player.api;

import jakarta.ws.rs.core.SecurityContext;
import java.security.Principal;

public class PlayerSecurityContext implements SecurityContext {

    private final String playerId;
    private final boolean secure;

    public PlayerSecurityContext(String playerId, boolean secure) {
        this.playerId = playerId;
        this.secure = secure;
    }

    @Override
    public Principal getUserPrincipal() {
        return () -> playerId;
    }

    @Override
    public boolean isUserInRole(String role) {
        return false;
    }

    @Override
    public boolean isSecure() {
        return secure;
    }

    @Override
    public String getAuthenticationScheme() {
        return "Bearer";
    }
}
