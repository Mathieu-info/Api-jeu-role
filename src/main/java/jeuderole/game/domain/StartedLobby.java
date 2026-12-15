package jeuderole.game.domain;

import java.util.List;

public record StartedLobby(LobbyId lobbyId, List<Participant> participants) {}
