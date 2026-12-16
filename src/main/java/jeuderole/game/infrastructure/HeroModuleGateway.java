package jeuderole.game.infrastructure;

import java.util.List;
import jeuderole.game.domain.AttackReport;
import jeuderole.game.domain.GameId;
import jeuderole.game.domain.HeroGateway;
import jeuderole.game.domain.HeroId;
import jeuderole.game.domain.HeroView;
import jeuderole.game.domain.PlayerId;
import jeuderole.hero.application.AssignHeroesToGameCommand;
import jeuderole.hero.application.AssignHeroesToGameUseCase;
import jeuderole.hero.application.AttackHeroCommand;
import jeuderole.hero.application.AttackHeroUseCase;
import jeuderole.hero.application.AttackOutput;
import jeuderole.hero.application.GetHeroesPublicUseCase;
import jeuderole.hero.application.ReleaseHeroesFromGameUseCase;

public class HeroModuleGateway implements HeroGateway {

    private final AssignHeroesToGameUseCase assignHeroesToGameUseCase;
    private final ReleaseHeroesFromGameUseCase releaseHeroesFromGameUseCase;
    private final AttackHeroUseCase attackHeroUseCase;
    private final GetHeroesPublicUseCase getHeroesPublicUseCase;

    public HeroModuleGateway(
            AssignHeroesToGameUseCase assignHeroesToGameUseCase,
            ReleaseHeroesFromGameUseCase releaseHeroesFromGameUseCase,
            AttackHeroUseCase attackHeroUseCase,
            GetHeroesPublicUseCase getHeroesPublicUseCase) {
        this.assignHeroesToGameUseCase = assignHeroesToGameUseCase;
        this.releaseHeroesFromGameUseCase = releaseHeroesFromGameUseCase;
        this.attackHeroUseCase = attackHeroUseCase;
        this.getHeroesPublicUseCase = getHeroesPublicUseCase;
    }

    @Override
    public void enterGame(GameId gameId, List<HeroId> heroIds) {
        assignHeroesToGameUseCase.execute(
                new AssignHeroesToGameCommand(gameId.value(), ids(heroIds)));
    }

    @Override
    public void leaveGame(List<HeroId> heroIds) {
        releaseHeroesFromGameUseCase.execute(ids(heroIds));
    }

    @Override
    public AttackReport attack(PlayerId requester, HeroId attacker, HeroId target) {
        AttackOutput o =
                attackHeroUseCase.execute(
                        new AttackHeroCommand(requester.value(), attacker.value(), target.value()));
        return new AttackReport(
                new HeroId(o.attackerId()),
                new HeroId(o.targetId()),
                o.roll(),
                o.attackTotal(),
                o.targetArmorClass(),
                o.outcome(),
                o.damage(),
                o.targetHitPoints().current(),
                o.targetHitPoints().max(),
                o.targetDefeated(),
                o.experienceGained(),
                o.itemGained() == null ? null : o.itemGained().id(),
                o.itemGained() == null ? null : o.itemGained().name(),
                new GameId(o.gameId()));
    }

    @Override
    public List<HeroView> viewsOf(List<HeroId> heroIds) {
        return getHeroesPublicUseCase.execute(ids(heroIds)).stream()
                .map(
                        h ->
                                new HeroView(
                                        new HeroId(h.id()),
                                        h.name(),
                                        new PlayerId(h.playerId()),
                                        h.level(),
                                        h.currentHitPoints(),
                                        h.maxHitPoints()))
                .toList();
    }

    private List<String> ids(List<HeroId> heroIds) {
        return heroIds.stream().map(HeroId::value).toList();
    }
}
