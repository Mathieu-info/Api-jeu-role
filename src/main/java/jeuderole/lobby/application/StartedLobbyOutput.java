package jeuderole.lobby.application;

import java.util.List;

public record StartedLobbyOutput(String lobbyId, List<Participant> participants) {

    public record Participant(String heroId, String playerId) {}
}
