package jeuderole.lobby.domain;

public class LobbyFactory {

    private final OpenLobbyPolicy openLobbyPolicy;

    public LobbyFactory(OpenLobbyPolicy openLobbyPolicy) {
        this.openLobbyPolicy = openLobbyPolicy;
    }

    public Lobby create(PlayerId host, String pseudonym) {
        openLobbyPolicy.ensureNotInAnyOpenLobby(host);
        return Lobby.openedBy(host, pseudonym);
    }
}
