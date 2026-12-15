package jeuderole.player.application;

import java.util.Optional;
import jeuderole.player.domain.Email;
import jeuderole.player.domain.Player;
import jeuderole.player.domain.PasswordHasher;
import jeuderole.player.domain.PlayerRepository;
import jeuderole.player.domain.Session;
import jeuderole.player.domain.SessionRepository;
import jeuderole.player.domain.SessionToken;
import jeuderole.player.domain.exception.InvalidCredentialsException;

public class LoginUseCase {

    private final PlayerRepository playerRepository;
    private final SessionRepository sessionRepository;
    private final PasswordHasher passwordHasher;

    public LoginUseCase(
            PlayerRepository playerRepository,
            SessionRepository sessionRepository,
            PasswordHasher passwordHasher) {
        this.playerRepository = playerRepository;
        this.sessionRepository = sessionRepository;
        this.passwordHasher = passwordHasher;
    }

    public SessionOutput execute(LoginCommand command) {
        Optional<Player> found =
                Email.isValid(command.email())
                        ? playerRepository.findByEmail(new Email(command.email()))
                        : Optional.empty();

        Player player =
                found.filter(p -> p.acceptsPassword(command.password(), passwordHasher))
                        .orElseThrow(InvalidCredentialsException::new);

        Session session = new Session(SessionToken.generate(), player.id());
        sessionRepository.save(session);
        return new SessionOutput(player.id().value(), session.token().value());
    }
}
