package jeuderole.hero;

import org.glassfish.jersey.server.ResourceConfig;
import jeuderole.hero.api.AlreadyUsedHeroNameExceptionMapper;
import jeuderole.hero.api.CreateHeroRequestMapper;
import jeuderole.hero.api.HeroExceptionMapper;
import jeuderole.hero.api.HeroNotFoundExceptionMapper;
import jeuderole.hero.api.HeroResource;
import jeuderole.hero.api.HeroResponseMapper;
import jeuderole.hero.application.CreateHeroUseCase;
import jeuderole.hero.application.GetHeroUseCase;
import jeuderole.hero.application.HeroOutputMapper;
import jeuderole.hero.domain.HeroFactory;
import jeuderole.hero.domain.HeroRepository;
import jeuderole.hero.infrastructure.HeroPersistenceMapper;
import jeuderole.hero.infrastructure.InMemoryHeroRepository;

public class HeroInstaller {

    public void install(ResourceConfig resourceConfig) {
        HeroRepository heroRepository = new InMemoryHeroRepository(new HeroPersistenceMapper());

        // APPLICATION
        HeroOutputMapper outputMapper = new HeroOutputMapper();
        CreateHeroUseCase createHeroUseCase =
                new CreateHeroUseCase(new HeroFactory(heroRepository), heroRepository, outputMapper);
        GetHeroUseCase getHeroUseCase = new GetHeroUseCase(heroRepository, outputMapper);

        // API
        resourceConfig.register(
                new HeroResource(
                        createHeroUseCase,
                        new CreateHeroRequestMapper(),
                        getHeroUseCase,
                        new HeroResponseMapper()));
        resourceConfig.register(new HeroExceptionMapper());
        resourceConfig.register(new HeroNotFoundExceptionMapper());
        resourceConfig.register(new AlreadyUsedHeroNameExceptionMapper());
    }
}
