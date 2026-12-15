package jeuderole.lobby.infrastructure;

import jeuderole.lobby.domain.*;

import java.util.List;

public class LobbyPersistenceMapper {

    public LobbyPersistenceModel toPersistence(Lobby lobby) {
        List<LobbyPersistenceModel.MemberModel> members =
                lobby.members().stream()
                        .map(
                                m ->
                                        new LobbyPersistenceModel.MemberModel(
                                                m.playerId().value(),
                                                m.pseudonym(),
                                                m.hasSelectedHero() ? m.hero().id().value() : null,
                                                m.hasSelectedHero() ? m.hero().name() : null))
                        .toList();
        return new LobbyPersistenceModel(lobby.id().value(), lobby.state().name(), members);
    }

    public Lobby toDomain(LobbyPersistenceModel model) {
        List<LobbyMember> members =
                model.members().stream()
                        .map(
                                m ->
                                        new LobbyMember(
                                                new PlayerId(m.playerId()),
                                                m.pseudonym(),
                                                m.heroId() == null
                                                        ? null
                                                        : new SelectedHero(new HeroId(m.heroId()), m.heroName())))
                        .toList();
        return new Lobby(new LobbyId(model.id()), LobbyState.valueOf(model.state()), members);
    }
}
