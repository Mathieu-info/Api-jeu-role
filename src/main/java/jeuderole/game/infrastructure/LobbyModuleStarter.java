package jeuderole.game.infrastructure;

import jeuderole.game.domain.HeroId;
import jeuderole.game.domain.LobbyId;
import jeuderole.game.domain.LobbyStarter;
import jeuderole.game.domain.Participant;
import jeuderole.game.domain.PlayerId;
import jeuderole.game.domain.StartedLobby;
import jeuderole.lobby.application.StartLobbyCommand;
import jeuderole.lobby.application.StartLobbyUseCase;
import jeuderole.lobby.application.StartedLobbyOutput;

public class LobbyModuleStarter implements LobbyStarter {

    private final StartLobbyUseCase startLobbyUseCase;

    public LobbyModuleStarter(StartLobbyUseCase startLobbyUseCase) {
        this.startLobbyUseCase = startLobbyUseCase;
    }

    @Override
    public StartedLobby start(LobbyId lobbyId, PlayerId requester) {
        StartedLobbyOutput output =
                startLobbyUseCase.execute(new StartLobbyCommand(lobbyId.value(), requester.value()));
        return new StartedLobby(
                new LobbyId(output.lobbyId()),
                output.participants().stream()
                        .map(p -> new Participant(new HeroId(p.heroId()), new PlayerId(p.playerId())))
                        .toList());
    }
}
