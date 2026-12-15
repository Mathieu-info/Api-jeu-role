package jeuderole.game.infrastructure;

import java.util.List;

public record GamePersistenceModel(
        String id,
        String lobbyId,
        List<ParticipantModel> participants,
        List<String> defeatedHeroIds,
        String state,
        String winnerHeroId) {

    public record ParticipantModel(String heroId, String playerId) {}
}
