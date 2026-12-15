package jeuderole.player.domain;

import jeuderole.player.domain.exception.PasswordTooShortException;


public final class Password {

    private static final int MINIMUM_LENGTH = 8;

    private final String value;

    public Password(String value) {
        if (value == null || value.length() < MINIMUM_LENGTH) {
            throw new PasswordTooShortException(MINIMUM_LENGTH);
        }
        this.value = value;
    }

    public String value() {
        return value;
    }

    @Override
    public String toString() {
        return "Password[****]";
    }
}
