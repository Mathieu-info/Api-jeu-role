package lobbie.config.lobby.domain.pasImportant2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lobby {
    private static final int MAX_CAPACITY = 4;

    private final String id;
    private final LobbyState state;
    private final String hostId;
    private final List<LobbyPlayerHeroInfo> players;

    private Lobby(String id, LobbyState state, String hostId, List<LobbyPlayerHeroInfo> players) {
        this.id = id;
        this.state = state;
        this.hostId = hostId;
        this.players = new ArrayList<>(players);
    }

    public static Lobby create(String id, String hostId, String hostPseudonym) {
        // Critère : l'hôte est le premier membre, sans héros sélectionné au départ (hero: null)
        LobbyPlayerHeroInfo host = new LobbyPlayerHeroInfo(hostId, hostPseudonym, null);
        return new Lobby(id, LobbyState.OPEN, hostId, List.of(host));
    }

    public boolean containsPlayer(String playerId) {
        return players.stream().anyMatch(p -> p.getPlayerId().equals(playerId));
    }

    public String getId() {
        return id;
    }

    public LobbyState getState() {
        return state;
    }

    public String getHostId() {
        return hostId;
    }

    public List<LobbyPlayerHeroInfo> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public int getAvailableSeats() {
        // Critère : 4 places max - 1 hôte = 3 places restantes
        return MAX_CAPACITY - players.size();
    }
}
