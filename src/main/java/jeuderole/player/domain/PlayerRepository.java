package jeuderole.player.domain;

import java.util.Optional;


public interface PlayerRepository {

    void save(Player player);

    Player fetchById(PlayerId id);

    Optional<Player> findByEmail(Email email);

    boolean existsByPseudonym(Pseudonym pseudonym);

    boolean existsByEmail(Email email);
}
