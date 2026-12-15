package jeuderole.hero.domain;

import jeuderole.hero.domain.exception.AlreadyUsedHeroNameException;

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
