package jeuderole.player.infrastructure;

import jeuderole.player.domain.Email;
import jeuderole.player.domain.PasswordHash;
import jeuderole.player.domain.Player;
import jeuderole.player.domain.PlayerId;
import jeuderole.player.domain.Pseudonym;

public class PlayerPersistenceMapper {

    public PlayerPersistenceModel toPersistence(Player player) {
        return new PlayerPersistenceModel(
                player.id().value(),
                player.pseudonym().value(),
                player.email().value(),
                player.passwordHash().value());
    }

    public Player toDomain(PlayerPersistenceModel model) {
        return new Player(
                new PlayerId(model.id()),
                new Pseudonym(model.pseudonym()),
                new Email(model.email()),
                new PasswordHash(model.passwordHash()));
    }
}
