package jeuderole.lobby.application;

import jeuderole.lobby.domain.Lobby;
import jeuderole.lobby.domain.LobbyMember;

import java.util.List;

public class LobbyOutputMapper {

    public LobbyOutput toOutput(Lobby lobby) {
        List<LobbyOutput.MemberOutput> players = lobby.members().stream().map(this::member).toList();
        return new LobbyOutput(
                lobby.id().value(),
                lobby.state().name(),
                lobby.hostId().map(host -> host.value()).orElse(null),
                players,
                lobby.availableSeats());
    }

    public LobbySummaryOutput toSummary(Lobby lobby) {
        return new LobbySummaryOutput(
                lobby.id().value(),
                lobby.hostId().orElseThrow().value(),
                lobby.members().size(),
                Lobby.MAX_PLAYERS);
    }

    private LobbyOutput.MemberOutput member(LobbyMember member) {
        LobbyOutput.HeroOutput hero =
                member.hasSelectedHero()
                        ? new LobbyOutput.HeroOutput(member.hero().id().value(), member.hero().name())
                        : null;
        return new LobbyOutput.MemberOutput(member.playerId().value(), member.pseudonym(), hero);
    }
}
