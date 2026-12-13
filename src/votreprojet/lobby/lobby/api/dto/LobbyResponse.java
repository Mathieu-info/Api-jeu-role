package votreprojet.lobby.lobby.api.dto;

import java.util.List;

public record LobbyResponse(
        String id,
        String state,
        String hostId,
        List<PlayerDto> players,
        int availableSeats) {
    public record PlayerDto(String playerId, String pseudonym, HeroDto hero) {}
    public record HeroDto(String id, String name) {}
}
