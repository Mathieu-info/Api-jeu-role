package jeuderole.game.application;

import jeuderole.game.domain.AttackReport;
import jeuderole.game.domain.Game;
import jeuderole.game.domain.GameRepository;
import jeuderole.game.domain.HeroGateway;
import jeuderole.game.domain.HeroId;
import jeuderole.game.domain.PlayerId;


public class AttackUseCase {

    private final HeroGateway heroGateway;
    private final GameRepository gameRepository;

    public AttackUseCase(HeroGateway heroGateway, GameRepository gameRepository) {
        this.heroGateway = heroGateway;
        this.gameRepository = gameRepository;
    }

    public AttackOutput execute(AttackCommand command) {
        // ÉTAPE 9-3 — le héros fait l'attaque (404, 403, 409, 422 possibles : voir le module héros).
        AttackReport report =
                heroGateway.attack(
                        new PlayerId(command.playerId()),
                        new HeroId(command.attackerId()),
                        new HeroId(command.targetHeroId()));

        // ÉTAPE 9-4 — la partie enregistre l'élimination éventuelle.
        Game game = gameRepository.fetchById(report.gameId());
        if (report.targetDefeated()) {
            game.recordDefeat(report.targetId());
            gameRepository.save(game);
            // ÉTAPE 9-5 — partie terminée : les héros récupèrent leurs points de vie et la quittent.
            if (game.isFinished()) {
                heroGateway.leaveGame(game.heroIds());
            }
        }

        return new AttackOutput(
                report.attackerId().value(),
                report.targetId().value(),
                report.roll(),
                report.attackTotal(),
                report.targetArmorClass(),
                report.outcome(),
                report.damage(),
                report.targetCurrentHitPoints(),
                report.targetMaxHitPoints(),
                report.targetDefeated(),
                report.experienceGained(),
                report.itemGainedId(),
                report.itemGainedName(),
                game.state().name());
    }
}
