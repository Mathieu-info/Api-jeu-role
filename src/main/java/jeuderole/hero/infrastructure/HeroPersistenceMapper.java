package jeuderole.hero.infrastructure;

import jeuderole.hero.domain.ExperiencePoints;
import jeuderole.hero.domain.Health;
import jeuderole.hero.domain.Hero;
import jeuderole.hero.domain.HeroClass;
import jeuderole.hero.domain.HeroId;
import jeuderole.hero.domain.HeroName;
import jeuderole.hero.domain.Level;
import jeuderole.hero.domain.MagicPoints;
import jeuderole.hero.domain.PlayerId;

public class HeroPersistenceMapper {

    public HeroPersistenceModel toPersistence(Hero hero) {
        return new HeroPersistenceModel(
                hero.id().value(),
                hero.playerId().value(),
                hero.name().value(),
                hero.heroClass().name(),
                hero.level().value(),
                hero.experiencePoints().value(),
                hero.health().current(),
                hero.health().max(),
                hero.magicPoints().current(),
                hero.magicPoints().max());
    }

    public Hero toDomain(HeroPersistenceModel model) {
        return new Hero(
                new HeroId(model.id()),
                new PlayerId(model.playerId()),
                new HeroName(model.name()),
                HeroClass.valueOf(model.heroClass()),
                new Level(model.level()),
                new ExperiencePoints(model.experiencePoints()),
                new Health(model.currentHealth(), model.maxHealth()),
                new MagicPoints(model.currentMagic(), model.maxMagic()));
    }
}
