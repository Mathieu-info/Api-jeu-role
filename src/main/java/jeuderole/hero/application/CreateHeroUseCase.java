package jeuderole.hero.application;

import jeuderole.hero.domain.Hero;
import jeuderole.hero.domain.HeroFactory;
import jeuderole.hero.domain.HeroRepository;

/**
 * APPLICATION — use case "Créer un héros" : UNE intention = UNE classe = UNE méthode (execute).
 *
 * <p>Il ORCHESTRE seulement (créer, sauvegarder, traduire) : aucune règle d'affaires ici.
 */
public class CreateHeroUseCase {

    private final HeroFactory heroFactory;
    private final HeroRepository heroRepository;
    private final HeroOutputMapper outputMapper;

    public CreateHeroUseCase(
            HeroFactory heroFactory, HeroRepository heroRepository, HeroOutputMapper outputMapper) {
        this.heroFactory = heroFactory;
        this.heroRepository = heroRepository;
        this.outputMapper = outputMapper;
    }

    public HeroOutput execute(CreateHeroCommand command) {
        // ÉTAPE 1-4 — La FACTORY crée le héros ; une règle brisée lance une exception du domaine.
        Hero hero = heroFactory.create(command.playerId(), command.name(), command.heroClass());

        // ÉTAPE 1-5 — On sauvegarde via le PORT HeroRepository (mémoire aujourd'hui, base demain).
        heroRepository.save(hero);

        // ÉTAPE 1-6 — On traduit l'agrégat en sortie.
        return outputMapper.toOutput(hero);
    }
}
