package jeuderole.player.application;

import jeuderole.player.domain.SessionRepository;
import jeuderole.player.domain.SessionToken;
import jeuderole.player.domain.exception.NotAuthenticatedException;

public class AuthenticateUseCase {

    private final SessionRepository sessionRepository;

    public AuthenticateUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public String execute(String token) {
        if (token == null || token.isBlank()) {
            throw new NotAuthenticatedException();
        }
        return sessionRepository.fetchByToken(new SessionToken(token)).playerId().value();
    }
}
