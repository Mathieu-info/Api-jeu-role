package votreprojet.lobby.lobby.infrastructure;

import java.util.List;

public record LobbyPersistenceModel(
        String id, String state, String hostId, List<MemberModel> members) {
    public record MemberModel(String playerId, String pseudonym, String heroId, String heroName) {}
}
