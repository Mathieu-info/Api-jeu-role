package jeuderole.hero.application;

import jeuderole.hero.domain.Hero;
import jeuderole.hero.domain.HeroId;
import jeuderole.hero.domain.HeroRepository;
import jeuderole.hero.domain.PlayerId;
import jeuderole.hero.domain.exception.HeroNotFoundException;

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

        Hero hero = heroRepository.fetchById(heroId);

        if (!hero.isOwnedBy(playerId)) {
            throw new HeroNotFoundException(heroId);
        }

        return outputMapper.toOutput(hero);
    }
}
