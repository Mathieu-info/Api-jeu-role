package jeuderole.player.domain;

import java.util.Locale;
import java.util.regex.Pattern;
import jeuderole.player.domain.exception.InvalidPseudonymException;

public record Pseudonym(String value) {

    private static final Pattern FORMAT = Pattern.compile("^[A-Za-z0-9_]{3,20}$");

    public Pseudonym {
        if (value == null || !FORMAT.matcher(value).matches()) {
            throw new InvalidPseudonymException();
        }
    }

    public String normalized() {
        return value.toLowerCase(Locale.ROOT);
    }
}
