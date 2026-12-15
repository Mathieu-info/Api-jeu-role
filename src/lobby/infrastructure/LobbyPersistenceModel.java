package jeuderole.lobby.infrastructure;

import java.util.List;

public record LobbyPersistenceModel(String id, String state, List<MemberModel> members) {

    public record MemberModel(String playerId, String pseudonym, String heroId, String heroName) {}
}
