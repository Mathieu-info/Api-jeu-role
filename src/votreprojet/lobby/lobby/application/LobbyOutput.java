package votreprojet.lobby.lobby.application;

import java.util.List;

public record LobbyOutput(
        String id, String state, String hostId, List<MemberOutput> players, int availableSeats) {
    public record MemberOutput(String playerId, String pseudonym, HeroOutput hero) {}
    public record HeroOutput(String id, String name) {}
}
