package jeuderole.lobby.api;

import jeuderole.lobby.api.dto.LobbyResponse;
import jeuderole.lobby.api.dto.LobbySummaryResponse;
import jeuderole.lobby.application.LobbyOutput;
import jeuderole.lobby.application.LobbySummaryOutput;

public class LobbyResponseMapper {

    public LobbyResponse toResponse(LobbyOutput lobby) {
        return new LobbyResponse(
                lobby.id(),
                lobby.state(),
                lobby.hostId(),
                lobby.players().stream()
                        .map(
                                player ->
                                        new LobbyResponse.Player(
                                                player.playerId(),
                                                player.pseudonym(),
                                                player.hero() == null
                                                        ? null
                                                        : new LobbyResponse.Hero(
                                                                player.hero().id(), player.hero().name())))
                        .toList(),
                lobby.availableSeats());
    }

    public LobbySummaryResponse toSummary(LobbySummaryOutput lobby) {
        return new LobbySummaryResponse(
                lobby.id(), lobby.hostId(), lobby.playerCount(), lobby.maxPlayers());
    }
}
