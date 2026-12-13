package votreprojet.lobby.lobby;

import org.glassfish.jersey.server.ResourceConfig;
import votreprojet.lobby.lobby.api.LobbyExceptionMapper;
import votreprojet.lobby.lobby.api.LobbyResource;
import votreprojet.lobby.lobby.api.LobbyResponseMapper;
import votreprojet.lobby.lobby.application.CreateLobbyUseCase;
import votreprojet.lobby.lobby.application.GetLobbyUseCase;
import votreprojet.lobby.lobby.application.JoinLobbyUseCase;
import votreprojet.lobby.lobby.application.LeaveLobbyUseCase;
import votreprojet.lobby.lobby.application.ListOpenLobbiesUseCase;
import votreprojet.lobby.lobby.application.LobbyOutputMapper;
import votreprojet.lobby.lobby.domain.LobbyFactory;
import votreprojet.lobby.lobby.domain.LobbyRepository;
import votreprojet.lobby.lobby.infrastructure.InMemoryLobbyRepository;
import votreprojet.lobby.lobby.infrastructure.LobbyPersistenceMapper;

public class LobbyInstaller {

    private final LobbyRepository lobbyRepository;

    public LobbyInstaller() {
        this.lobbyRepository = new InMemoryLobbyRepository(new LobbyPersistenceMapper());
    }

    public void install(ResourceConfig resourceConfig) {
        LobbyOutputMapper outputMapper = new LobbyOutputMapper();

        CreateLobbyUseCase createLobbyUseCase =
                new CreateLobbyUseCase(new LobbyFactory(), lobbyRepository, outputMapper);
        ListOpenLobbiesUseCase listOpenLobbiesUseCase =
                new ListOpenLobbiesUseCase(lobbyRepository, outputMapper);
        GetLobbyUseCase getLobbyUseCase =
                new GetLobbyUseCase(lobbyRepository, outputMapper);
        JoinLobbyUseCase joinLobbyUseCase =
                new JoinLobbyUseCase(lobbyRepository, outputMapper);
        LeaveLobbyUseCase leaveLobbyUseCase =
                new LeaveLobbyUseCase(lobbyRepository);

        resourceConfig.register(
                new LobbyResource(
                        createLobbyUseCase,
                        listOpenLobbiesUseCase,
                        getLobbyUseCase,
                        joinLobbyUseCase,
                        leaveLobbyUseCase,
                        new LobbyResponseMapper()));

        resourceConfig.register(new LobbyExceptionMapper());
    }
}
