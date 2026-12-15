package jeuderole.hero.api;

import jeuderole.hero.api.dto.GetHeroResponse;
import jeuderole.hero.application.HeroOutput;

public class HeroResponseMapper {

    public GetHeroResponse toResponse(HeroOutput hero) {
        return new GetHeroResponse(
                hero.id(),
                hero.name(),
                hero.heroClass(),
                hero.level(),
                hero.experiencePoints(),
                new GetHeroResponse.Points(hero.currentHealth(), hero.maxHealth()),
                new GetHeroResponse.Points(hero.currentMagic(), hero.maxMagic()));
    }
}
