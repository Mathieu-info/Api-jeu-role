package votreprojet.lobby.lobby.infrastructure;

import java.util.List;
import votreprojet.lobby.lobby.domain.Lobby;
import votreprojet.lobby.lobby.domain.LobbyId;
import votreprojet.lobby.lobby.domain.LobbyMember;
import votreprojet.lobby.lobby.domain.LobbyState;
import votreprojet.lobby.lobby.infrastructure.LobbyPersistenceModel.MemberModel;

public class LobbyPersistenceMapper {

    public LobbyPersistenceModel toPersistence(Lobby lobby) {
        List<MemberModel> members = lobby.members().stream()
                .map(m -> new MemberModel(
                        m.playerId(),
                        m.pseudonym(),
                        m.hero() != null ? m.hero().id() : null,
                        m.hero() != null ? m.hero().name() : null))
                .toList();

        return new LobbyPersistenceModel(
                lobby.id().value(), lobby.state().name(), lobby.hostId(), members);
    }

    public Lobby toDomain(LobbyPersistenceModel model) {
        List<LobbyMember> members = model.members().stream()
                .map(m -> new LobbyMember(
                        m.playerId(),
                        m.pseudonym(),
                        m.heroId() != null
                                ? new LobbyMember.HeroSelection(m.heroId(), m.heroName())
                                : null))
                .toList();

        return new Lobby(
                new LobbyId(model.id()),
                LobbyState.valueOf(model.state()),
                model.hostId(),
                members);
    }
}
