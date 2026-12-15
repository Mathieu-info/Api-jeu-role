package jeuderole.player.domain;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Objects;

public record SessionToken(String value) {

    private static final SecureRandom RANDOM = new SecureRandom();

    public SessionToken {
        Objects.requireNonNull(value);
    }

    public static SessionToken generate() {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        return new SessionToken(Base64.getUrlEncoder().withoutPadding().encodeToString(bytes));
    }

    @Override
    public String toString() {
        return "SessionToken[****]";
    }
}
