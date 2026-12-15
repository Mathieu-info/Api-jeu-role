package jeuderole.player.domain;


public interface PasswordHasher {

    PasswordHash hash(Password password);

    boolean matches(String plainPassword, PasswordHash hash);
}
