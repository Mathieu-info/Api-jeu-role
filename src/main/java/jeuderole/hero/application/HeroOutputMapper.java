package jeuderole.hero.application;

import jeuderole.hero.domain.Hero;

/** APPLICATION — traduit l'agrégat en sortie : on extrait les valeurs en types simples. */
public class HeroOutputMapper {

    public HeroOutput toOutput(Hero hero) {
        return new HeroOutput(
                hero.id().value(),
                hero.playerId().value(),
                hero.name().value(),
                hero.heroClass().label(),
                hero.level().value(),
                hero.experiencePoints().value(),
                hero.health().current(),
                hero.health().max(),
                hero.magicPoints().current(),
                hero.magicPoints().max());
    }
}
