package votreprojet.lobby.lobby.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import votreprojet.lobby.lobby.domain.exception.AlreadyMemberException;
import votreprojet.lobby.lobby.domain.exception.ForbiddenLobbyActionException;
import votreprojet.lobby.lobby.domain.exception.GameAlreadyStartedException;
import votreprojet.lobby.lobby.domain.exception.LobbyFullException;
import votreprojet.lobby.lobby.domain.exception.LobbyNotFoundException;
import votreprojet.lobby.lobby.domain.exception.PlayerNotInLobbyException;

public class Lobby {

    public static final int MAX_PLAYERS = 4;

    private final LobbyId id;
    private LobbyState state;
    private String hostId;
    private final List<LobbyMember> members;

    public Lobby(LobbyId id, LobbyState state, String hostId, List<LobbyMember> members) {
        this.id = Objects.requireNonNull(id);
        this.state = Objects.requireNonNull(state);
        this.hostId = hostId;
        this.members = new ArrayList<>(Objects.requireNonNull(members));
    }

    public void addPlayer(LobbyMember newMember) {
        if (state == LobbyState.STARTED) {
            throw new GameAlreadyStartedException(id);
        }
        if (state == LobbyState.CLOSED) {
            throw new LobbyNotFoundException(id);
        }
        if (hasMember(newMember.playerId())) {
            throw new AlreadyMemberException(id, newMember.playerId());
        }
        if (members.size() >= MAX_PLAYERS) {
            throw new LobbyFullException(id);
        }
        members.add(newMember);
    }

    public void removePlayer(String requesterId, String targetPlayerId) {
        if (!requesterId.equals(targetPlayerId)) {
            throw new ForbiddenLobbyActionException("Un joueur ne peut retirer que lui-même.");
        }
        if (state == LobbyState.STARTED) {
            throw new GameAlreadyStartedException(id);
        }
        boolean removed = members.removeIf(m -> m.playerId().equals(targetPlayerId));
        if (!removed) {
            throw new PlayerNotInLobbyException(id, targetPlayerId);
        }

        if (members.isEmpty()) {
            this.state = LobbyState.CLOSED;
            this.hostId = null;
        } else if (targetPlayerId.equals(this.hostId)) {
            this.hostId = members.get(0).playerId();
        }
    }

    public boolean hasMember(String playerId) {
        return members.stream().anyMatch(m -> m.playerId().equals(playerId));
    }

    public void selectHero(String playerId, LobbyMember.HeroSelection hero) {
        Objects.requireNonNull(playerId);
        Objects.requireNonNull(hero);

        ensureLobbyIsOpen();

        LobbyMember member = members.stream()
                .filter(m -> m.playerId().equals(playerId))
                .findFirst()
                .orElseThrow(() -> new PlayerNotInLobbyException(id, playerId));

        members.set(
                members.indexOf(member),
                member.withHero(hero)
        );
    }

    private void ensureLobbyIsOpen() {
        if (state == LobbyState.STARTED) {
            throw new GameAlreadyStartedException(id);
        }

        if (state == LobbyState.CLOSED) {
            throw new LobbyNotFoundException(id);
        }
    }

    public void start() {
        ensureLobbyIsOpen();
        ensurePlayersAreReady();

        state = LobbyState.STARTED;
    }

    private void ensurePlayersAreReady() {
        if (members.isEmpty()) {
            throw new IllegalStateException(
                    "Le lobby doit contenir au moins un joueur.");
        }

        boolean allPlayersReady = members.stream()
                .allMatch(member -> member.hero() != null);

        if (!allPlayersReady) {
            throw new IllegalStateException(
                    "Tous les joueurs doivent choisir un héros.");
        }
    }

    public boolean isJoinable() {
        return state == LobbyState.OPEN && members.size() < MAX_PLAYERS;
    }

    public int availableSeats() {
        return MAX_PLAYERS - members.size();
    }

    public LobbyId id() {
        return id;
    }

    public LobbyState state() {
        return state;
    }

    public String hostId() {
        return hostId;
    }

    public boolean isHost(String playerId) {
        return Objects.equals(hostId, playerId);
    }

    public List<LobbyMember> members() {
        return Collections.unmodifiableList(members);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Lobby lobby && id.equals(lobby.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
