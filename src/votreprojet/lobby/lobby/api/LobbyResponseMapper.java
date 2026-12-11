package votreprojet.lobby.lobby.api;

import java.util.List;
import votreprojet.lobby.lobby.api.dto.LobbyResponse;
import votreprojet.lobby.lobby.api.dto.LobbyResponse.HeroDto;
import votreprojet.lobby.lobby.api.dto.LobbyResponse.PlayerDto;
import votreprojet.lobby.lobby.api.dto.LobbySummaryResponse;
import votreprojet.lobby.lobby.application.LobbyOutput;
import votreprojet.lobby.lobby.application.LobbySummaryOutput;

public class LobbyResponseMapper {

    public LobbyResponse toResponse(LobbyOutput output) {
        List<PlayerDto> players = output.players().stream()
                .map(p -> new PlayerDto(
                        p.playerId(),
                        p.pseudonym(),
                        p.hero() != null ? new HeroDto(p.hero().id(), p.hero().name()) : null))
                .toList();

        return new LobbyResponse(
                output.id(), output.state(), output.hostId(), players, output.availableSeats());
    }

    public LobbySummaryResponse toSummaryResponse(LobbySummaryOutput summary) {
        return new LobbySummaryResponse(
                summary.id(), summary.hostId(), summary.playerCount(), summary.maxPlayers());
    }
}
