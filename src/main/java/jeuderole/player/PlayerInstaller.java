package jeuderole.player;

import jeuderole.player.api.AuthenticationFilter;
import jeuderole.player.api.PlayerExceptionMapper;
import jeuderole.player.api.PlayerResource;
import jeuderole.player.api.PlayerResponseMapper;
import jeuderole.player.api.SessionResource;
import jeuderole.player.application.AuthenticateUseCase;
import jeuderole.player.application.CreatePlayerUseCase;
import jeuderole.player.application.GetPlayerUseCase;
import jeuderole.player.application.GetPseudonymUseCase;
import jeuderole.player.application.LoginUseCase;
import jeuderole.player.application.PlayerOutputMapper;
import jeuderole.player.domain.PasswordHasher;
import jeuderole.player.domain.PlayerFactory;
import jeuderole.player.domain.PlayerRepository;
import jeuderole.player.domain.SessionRepository;
import jeuderole.player.infrastructure.Argon2PasswordHasher;
import jeuderole.player.infrastructure.InMemoryPlayerRepository;
import jeuderole.player.infrastructure.InMemorySessionRepository;
import jeuderole.player.infrastructure.PlayerPersistenceMapper;
import org.glassfish.jersey.server.ResourceConfig;

public class PlayerInstaller {

    private final PlayerRepository playerRepository =
            new InMemoryPlayerRepository(new PlayerPersistenceMapper());
    private final SessionRepository sessionRepository = new InMemorySessionRepository();
    private final PasswordHasher passwordHasher = new Argon2PasswordHasher();
    private final GetPseudonymUseCase getPseudonymUseCase = new GetPseudonymUseCase(playerRepository);

    public void install(ResourceConfig resourceConfig) {
        PlayerOutputMapper outputMapper = new PlayerOutputMapper();
        resourceConfig.register(
                new PlayerResource(
                        new CreatePlayerUseCase(
                                new PlayerFactory(playerRepository, passwordHasher),
                                playerRepository,
                                outputMapper),
                        new GetPlayerUseCase(playerRepository, outputMapper),
                        new PlayerResponseMapper()));
        resourceConfig.register(
                new SessionResource(new LoginUseCase(playerRepository, sessionRepository, passwordHasher)));
        // Le filtre protège TOUTES les routes du projet (sauf J1 et J2).
        resourceConfig.register(new AuthenticationFilter(new AuthenticateUseCase(sessionRepository)));
        resourceConfig.register(new PlayerExceptionMapper());
    }

    /** API PUBLIQUE du module, exposée au module lobby. */
    public GetPseudonymUseCase getPseudonymUseCase() {
        return getPseudonymUseCase;
    }
}
