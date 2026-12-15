package jeuderole.game.domain;

public interface LobbyStarter {

    StartedLobby start(LobbyId lobbyId, PlayerId requester);
}
