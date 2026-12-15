package jeuderole.game.api;

import jeuderole.game.api.dto.AttackResponse;
import jeuderole.game.api.dto.GameResponse;
import jeuderole.game.application.AttackOutput;
import jeuderole.game.application.GameOutput;


public class GameResponseMapper {

    public GameResponse toGame(GameOutput game) {
        return new GameResponse(
                game.id(),
                game.lobbyId(),
                game.mode(),
                game.state(),
                game.winnerHeroId(),
                game.heroes().stream()
                        .map(
                                hero ->
                                        new GameResponse.Hero(
                                                hero.id(),
                                                hero.name(),
                                                hero.playerId(),
                                                hero.level(),
                                                new GameResponse.HitPoints(
                                                        hero.currentHitPoints(), hero.maxHitPoints())))
                        .toList());
    }

    public AttackResponse toAttack(AttackOutput attack) {
        return new AttackResponse(
                attack.attackerId(),
                attack.targetId(),
                attack.roll(),
                attack.attackTotal(),
                attack.targetArmorClass(),
                attack.outcome(),
                attack.damage(),
                new GameResponse.HitPoints(attack.targetCurrentHitPoints(), attack.targetMaxHitPoints()),
                attack.targetDefeated(),
                attack.experienceGained(),
                attack.itemGainedId() == null
                        ? null
                        : new AttackResponse.Item(attack.itemGainedId(), attack.itemGainedName()),
                attack.gameState());
    }
}
