package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.AlreadyUsedHeroNameException;

/**
 * DOMAINE — FACTORY : crée un NOUVEAU héros valide à partir de données brutes.
 *
 * <ol>
 *   <li>construit les objets-valeurs (chacun vérifie SA règle) ;
 *   <li>vérifie que le nom n'est pas déjà pris (via le port HeroRepository) ;
 *   <li>génère l'identité et applique les valeurs de départ : niveau 1, 0 expérience, vie et magie
 *       au maximum selon la classe.
 * </ol>
 *
 * <p>Elle reçoit des types simples (pas la commande) : le domaine ne dépend pas de l'application.
 */
public class HeroFactory {

    private final HeroRepository heroRepository;

    public HeroFactory(HeroRepository heroRepository) {
        this.heroRepository = heroRepository;
    }

    public Hero create(String playerId, String name, String heroClassLabel) {
        PlayerId player = new PlayerId(playerId);
        HeroName heroName = new HeroName(name);
        HeroClass heroClass = HeroClass.fromLabel(heroClassLabel);

        if (heroRepository.existsByName(heroName)) {
            throw new AlreadyUsedHeroNameException(heroName);
        }

        return new Hero(
                HeroId.generate(),
                player,
                heroName,
                heroClass,
                Level.first(),
                ExperiencePoints.none(),
                Health.full(heroClass.baseHealth()),
                MagicPoints.full(heroClass.baseMagic()));
    }
}
