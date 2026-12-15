package jeuderole.game.infrastructure;

import java.util.List;
import jeurole.game.domain.AttackReport;
import jeurole.game.domain.GameId;
import jeurole.game.domain.HeroGateway;
import jeurole.game.domain.HeroId;
import jeurole.game.domain.HeroView;
import jeurole.game.domain.PlayerId;
import jeurole.hero.application.AssignHeroesToGameCommand;
import jeurole.hero.application.AssignHeroesToGameUseCase;
import jeurole.hero.application.AttackHeroCommand;
import jeurole.hero.application.AttackHeroUseCase;
import jeurole.hero.application.AttackOutput;
import jeurole.hero.application.GetHeroesPublicUseCase;
import jeurole.hero.application.ReleaseHeroesFromGameUseCase;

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
