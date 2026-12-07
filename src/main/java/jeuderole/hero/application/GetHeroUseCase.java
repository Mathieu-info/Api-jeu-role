package jeuderole.hero.application;

import jeuderole.hero.domain.Hero;
import jeuderole.hero.domain.HeroId;
import jeuderole.hero.domain.HeroRepository;
import jeuderole.hero.domain.PlayerId;
import jeuderole.hero.domain.exception.HeroNotFoundException;

/** APPLICATION — use case "Consulter un héros" (une QUERY : il ne modifie rien). */
public class GetHeroUseCase {

    private final HeroRepository heroRepository;
    private final HeroOutputMapper outputMapper;

    public GetHeroUseCase(HeroRepository heroRepository, HeroOutputMapper outputMapper) {
        this.heroRepository = heroRepository;
        this.outputMapper = outputMapper;
    }

    public HeroOutput execute(GetHeroQuery query) {
        HeroId heroId = new HeroId(query.heroId());
        PlayerId playerId = new PlayerId(query.playerId());

        // ÉTAPE 2-3 — fetchById RÉHYDRATE le héros, ou lance HeroNotFoundException.
        Hero hero = heroRepository.fetchById(heroId);

        // ÉTAPE 2-4 — Il doit appartenir à ce joueur ; sinon "introuvable" (on ne révèle pas
        //             l'existence du héros d'un autre joueur).
        if (!hero.isOwnedBy(playerId)) {
            throw new HeroNotFoundException(heroId);
        }

        // ÉTAPE 2-5 — traduction en sortie.
        return outputMapper.toOutput(hero);
    }
}
