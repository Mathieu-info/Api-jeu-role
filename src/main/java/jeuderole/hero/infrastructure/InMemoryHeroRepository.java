package jeuderole.hero.infrastructure;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jeuderole.hero.domain.Hero;
import jeuderole.hero.domain.HeroId;
import jeuderole.hero.domain.HeroName;
import jeuderole.hero.domain.HeroRepository;
import jeuderole.hero.domain.exception.HeroNotFoundException;

/**
 * INFRASTRUCTURE — ADAPTATEUR de persistance en mémoire (implémente le port du domaine).
 *
 * <p>On ne stocke jamais le domaine directement : domaine -> modèle de persistance à l'écriture,
 * RÉHYDRATATION à la lecture. Les données disparaissent à l'arrêt du serveur.
 */
public class InMemoryHeroRepository implements HeroRepository {

    private final Map<String, HeroPersistenceModel> heroes = new ConcurrentHashMap<>();
    private final HeroPersistenceMapper persistenceMapper;

    public InMemoryHeroRepository(HeroPersistenceMapper persistenceMapper) {
        this.persistenceMapper = persistenceMapper;
    }

    @Override
    public void save(Hero hero) {
        HeroPersistenceModel model = persistenceMapper.toPersistence(hero);
        heroes.put(model.id(), model);
    }

    @Override
    public Hero fetchById(HeroId id) {
        HeroPersistenceModel model = heroes.get(id.value());
        if (model == null) {
            throw new HeroNotFoundException(id);
        }
        return persistenceMapper.toDomain(model);
    }

    @Override
    public boolean existsByName(HeroName name) {
        return heroes.values().stream().anyMatch(model -> model.name().equals(name.value()));
    }
}
