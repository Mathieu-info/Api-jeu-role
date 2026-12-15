package jeuderole.lobby.api.dto;

import java.util.List;

public record LobbyResponse(
        String id, String state, String hostId, List<Player> players, int availableSeats) {

    public record Player(String playerId, String pseudonym, Hero hero) {}

    public record Hero(String id, String name) {}
}
