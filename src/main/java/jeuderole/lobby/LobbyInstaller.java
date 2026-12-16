package jeuderole.lobby;

import jeuderole.hero.application.GetSelectableHeroUseCase;
import jeuderole.lobby.api.LobbyExceptionMapper;
import jeuderole.lobby.api.LobbyResource;
import jeuderole.lobby.api.LobbyResponseMapper;
import jeuderole.lobby.application.*;
import jeuderole.lobby.domain.*;
import jeuderole.lobby.infrastructure.HeroModuleDirectory;
import jeuderole.lobby.infrastructure.InMemoryLobbyRepository;
import jeuderole.lobby.infrastructure.LobbyPersistenceMapper;
import jeuderole.lobby.infrastructure.PlayerModuleDirectory;
import jeuderole.player.application.GetPseudonymUseCase;
import org.glassfish.jersey.server.ResourceConfig;

public class LobbyInstaller {

    private final LobbyRepository lobbyRepository =
            new InMemoryLobbyRepository(new LobbyPersistenceMapper());
    private final PlayerDirectory playerDirectory;
    private final HeroDirectory heroDirectory;
    private final LobbyOutputMapper outputMapper = new LobbyOutputMapper();
    private final StartLobbyUseCase startLobbyUseCase = new StartLobbyUseCase(lobbyRepository);

    public LobbyInstaller(
            GetPseudonymUseCase getPseudonymUseCase, GetSelectableHeroUseCase getSelectableHeroUseCase) {
        this.playerDirectory = new PlayerModuleDirectory(getPseudonymUseCase);
        this.heroDirectory = new HeroModuleDirectory(getSelectableHeroUseCase);
    }

    public void install(ResourceConfig resourceConfig) {
        OpenLobbyPolicy openLobbyPolicy = new OpenLobbyPolicy(lobbyRepository);
        resourceConfig.register(
                new LobbyResource(
                        new CreateLobbyUseCase(
                                new LobbyFactory(openLobbyPolicy), lobbyRepository, playerDirectory, outputMapper),
                        new ListLobbiesUseCase(lobbyRepository, outputMapper),
                        new GetLobbyUseCase(lobbyRepository, outputMapper),
                        new JoinLobbyUseCase(lobbyRepository, openLobbyPolicy, playerDirectory, outputMapper),
                        new LeaveLobbyUseCase(lobbyRepository),
                        new SelectHeroUseCase(lobbyRepository, heroDirectory, outputMapper),
                        new LobbyResponseMapper()));
        resourceConfig.register(new LobbyExceptionMapper());
    }

    public StartLobbyUseCase startLobbyUseCase() {
        return startLobbyUseCase;
    }
}
