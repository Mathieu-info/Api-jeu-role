package jeuderole.game.application;

public record AttackOutput(
        String attackerId,
        String targetId,
        int roll,
        int attackTotal,
        int targetArmorClass,
        String outcome,
        int damage,
        int targetCurrentHitPoints,
        int targetMaxHitPoints,
        boolean targetDefeated,
        int experienceGained,
        String itemGainedId,
        String itemGainedName,
        String gameState) {}
