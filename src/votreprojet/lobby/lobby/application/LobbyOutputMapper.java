package votreprojet.lobby.lobby.application;

import java.util.List;
import votreprojet.lobby.lobby.application.LobbyOutput.HeroOutput;
import votreprojet.lobby.lobby.application.LobbyOutput.MemberOutput;
import votreprojet.lobby.lobby.domain.Lobby;

public class LobbyOutputMapper {

    public LobbyOutput toOutput(Lobby lobby) {
        List<MemberOutput> players = lobby.members().stream()
                .map(m -> new MemberOutput(
                        m.playerId(),
                        m.pseudonym(),
                        m.hero() != null ? new HeroOutput(m.hero().id(), m.hero().name()) : null))
                .toList();

        return new LobbyOutput(
                lobby.id().value(),
                lobby.state().name(),
                lobby.hostId(),
                players,
                lobby.availableSeats());
    }

    public LobbySummaryOutput toSummary(Lobby lobby) {
        return new LobbySummaryOutput(
                lobby.id().value(),
                lobby.hostId(),
                lobby.members().size(),
                Lobby.MAX_PLAYERS);
    }
}
