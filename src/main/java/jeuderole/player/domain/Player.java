package jeuderole.player.domain;

import java.util.Objects;

public class Player {

    private final PlayerId id;
    private final Pseudonym pseudonym;
    private final Email email;
    private final PasswordHash passwordHash;

    public Player(PlayerId id, Pseudonym pseudonym, Email email, PasswordHash passwordHash) {
        this.id = Objects.requireNonNull(id);
        this.pseudonym = Objects.requireNonNull(pseudonym);
        this.email = Objects.requireNonNull(email);
        this.passwordHash = Objects.requireNonNull(passwordHash);
    }

    public boolean acceptsPassword(String plainPassword, PasswordHasher hasher) {
        return hasher.matches(plainPassword, passwordHash);
    }

    public boolean is(PlayerId other) {
        return id.equals(other);
    }

    public PlayerId id() {
        return id;
    }

    public Pseudonym pseudonym() {
        return pseudonym;
    }

    public Email email() {
        return email;
    }

    public PasswordHash passwordHash() {
        return passwordHash;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Player player && id.equals(player.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
