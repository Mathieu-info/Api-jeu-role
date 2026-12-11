package votreprojet.lobby.lobby.domain;

import java.util.List;

public class LobbyFactory {

    public Lobby create(String creatorId, String creatorPseudonym) {
        LobbyMember host = new LobbyMember(creatorId, creatorPseudonym, null);
        return new Lobby(LobbyId.generate(), LobbyState.OPEN, creatorId, List.of(host));
    }
}
