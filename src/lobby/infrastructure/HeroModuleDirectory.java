package jeuderole.lobby.infrastructure;

import jeuderole.hero.application.GetHeroQuery;
import jeuderole.hero.application.GetSelectableHeroUseCase;
import jeuderole.hero.application.SelectableHeroOutput;
import jeuderole.lobby.domain.HeroDirectory;
import jeuderole.lobby.domain.HeroId;
import jeuderole.lobby.domain.PlayerId;
import jeuderole.lobby.domain.SelectableHero;

public class HeroModuleDirectory implements HeroDirectory {

    private final GetSelectableHeroUseCase getSelectableHeroUseCase;

    public HeroModuleDirectory(GetSelectableHeroUseCase getSelectableHeroUseCase) {
        this.getSelectableHeroUseCase = getSelectableHeroUseCase;
    }

    @Override
    public SelectableHero fetchSelectableHero(HeroId heroId, PlayerId playerId) {
        SelectableHeroOutput hero =
                getSelectableHeroUseCase.execute(new GetHeroQuery(heroId.value(), playerId.value()));
        return new SelectableHero(new HeroId(hero.id()), hero.name(), hero.inGame());
    }
}
