package jeuderole.hero.application;

import jeuderole.hero.domain.Hero;
import jeuderole.hero.domain.HeroFactory;
import jeuderole.hero.domain.HeroRepository;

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
        Hero hero = heroFactory.create(command.playerId(), command.name(), command.heroClass());

        heroRepository.save(hero);

        return outputMapper.toOutput(hero);
    }
}
