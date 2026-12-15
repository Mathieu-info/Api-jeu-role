package jeuderole.lobby.domain;

import jeuderole.lobby.domain.exception.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


public class Lobby {

    public static final int MAX_PLAYERS = 4;
    public static final int MIN_PLAYERS_TO_START = 2;

    private final LobbyId id;
    private LobbyState state;
    private final List<LobbyMember> members;

    public Lobby(LobbyId id, LobbyState state, List<LobbyMember> members) {
        this.id = Objects.requireNonNull(id);
        this.state = Objects.requireNonNull(state);
        this.members = new ArrayList<>(members);
    }

    public static Lobby openedBy(PlayerId host, String pseudonym) {
        return new Lobby(
                LobbyId.generate(),
                LobbyState.OPEN,
                List.of(new LobbyMember(host, pseudonym, null)));
    }

    public void join(PlayerId playerId, String pseudonym) {
        ensureNotStarted();
        if (hasMember(playerId)) {
            throw new AlreadyMemberException();
        }
        if (members.size() >= MAX_PLAYERS) {
            throw new LobbyFullException(MAX_PLAYERS);
        }
        members.add(new LobbyMember(playerId, pseudonym, null));
    }

    public void leave(PlayerId playerId) {
        ensureNotStarted();
        LobbyMember member = memberOrThrow(playerId);
        members.remove(member);
        if (members.isEmpty()) {
            this.state = LobbyState.CLOSED;
        }
    }

    public void selectHero(PlayerId playerId, SelectedHero hero) {
        ensureNotStarted();
        LobbyMember member = memberOrThrow(playerId);
        members.set(members.indexOf(member), member.withHero(hero));
    }


    public void start(PlayerId requester) {
        if (!isHost(requester)) {
            throw new NotHostException();
        }
        ensureNotStarted();
        if (members.size() < MIN_PLAYERS_TO_START) {
            throw new NotEnoughPlayersException(MIN_PLAYERS_TO_START);
        }
        if (!members.stream().allMatch(LobbyMember::hasSelectedHero)) {
            throw new PlayersNotReadyException();
        }
        this.state = LobbyState.STARTED;
    }

    private void ensureNotStarted() {
        if (state == LobbyState.STARTED) {
            throw new GameAlreadyStartedException();
        }
    }

    private LobbyMember memberOrThrow(PlayerId playerId) {
        return members.stream()
                .filter(member -> member.playerId().equals(playerId))
                .findFirst()
                .orElseThrow(PlayerNotInLobbyException::new);
    }

    public boolean hasMember(PlayerId playerId) {
        return members.stream().anyMatch(member -> member.playerId().equals(playerId));
    }

    public boolean isHost(PlayerId playerId) {
        return hostId().map(playerId::equals).orElse(false);
    }

    public Optional<PlayerId> hostId() {
        return members.stream().findFirst().map(LobbyMember::playerId);
    }

    public boolean isOpen() {
        return state == LobbyState.OPEN;
    }

    public boolean hasAvailableSeat() {
        return members.size() < MAX_PLAYERS;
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

    public List<LobbyMember> members() {
        return List.copyOf(members);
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
