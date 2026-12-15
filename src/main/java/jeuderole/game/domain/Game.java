package jeuderole.game.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class Game {

    public static final String MODE = "FREE_FOR_ALL";

    private final GameId id;
    private final LobbyId lobbyId;
    private final List<Participant> participants;
    private final Set<HeroId> defeated;
    private GameState state;
    private HeroId winner;

    public Game(
            GameId id,
            LobbyId lobbyId,
            List<Participant> participants,
            Set<HeroId> defeated,
            GameState state,
            HeroId winner) {
        this.id = Objects.requireNonNull(id);
        this.lobbyId = Objects.requireNonNull(lobbyId);
        this.participants = new ArrayList<>(participants);
        this.defeated = new HashSet<>(defeated);
        this.state = Objects.requireNonNull(state);
        this.winner = winner;
    }

    /** Un héros vient d'être éliminé. S'il n'en reste qu'un debout, la partie prend fin et il la gagne. */
    public void recordDefeat(HeroId hero) {
        if (state == GameState.FINISHED) {
            return;
        }
        defeated.add(hero);
        List<HeroId> standing = standingHeroes();
        if (standing.size() == 1) {
            this.state = GameState.FINISHED;
            this.winner = standing.get(0);
        }
    }

    private List<HeroId> standingHeroes() {
        return participants.stream()
                .map(Participant::heroId)
                .filter(hero -> !defeated.contains(hero))
                .toList();
    }

    public boolean hasPlayer(PlayerId player) {
        return participants.stream().anyMatch(p -> p.playerId().equals(player));
    }

    public boolean isFinished() {
        return state == GameState.FINISHED;
    }

    public List<HeroId> heroIds() {
        return participants.stream().map(Participant::heroId).toList();
    }

    public GameId id() {
        return id;
    }

    public LobbyId lobbyId() {
        return lobbyId;
    }

    public List<Participant> participants() {
        return List.copyOf(participants);
    }

    public Set<HeroId> defeated() {
        return Set.copyOf(defeated);
    }

    public GameState state() {
        return state;
    }

    public Optional<HeroId> winner() {
        return Optional.ofNullable(winner);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Game game && id.equals(game.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
