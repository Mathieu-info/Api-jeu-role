package jeuderole.player.domain;

import jeuderole.player.domain.exception.EmailTakenException;
import jeuderole.player.domain.exception.PseudonymTakenException;

public class PlayerFactory {

    private final PlayerRepository playerRepository;
    private final PasswordHasher passwordHasher;

    public PlayerFactory(PlayerRepository playerRepository, PasswordHasher passwordHasher) {
        this.playerRepository = playerRepository;
        this.passwordHasher = passwordHasher;
    }

    public Player create(String pseudonym, String email, String password) {
        Pseudonym playerPseudonym = new Pseudonym(pseudonym);
        Email playerEmail = new Email(email);
        Password playerPassword = new Password(password);

        if (playerRepository.existsByPseudonym(playerPseudonym)) {
            throw new PseudonymTakenException();
        }
        if (playerRepository.existsByEmail(playerEmail)) {
            throw new EmailTakenException();
        }
        return new Player(
                PlayerId.generate(), playerPseudonym, playerEmail, passwordHasher.hash(playerPassword));
    }
}
