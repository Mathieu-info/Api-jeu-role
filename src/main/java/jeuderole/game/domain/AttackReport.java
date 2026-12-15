package jeuderole.game.domain;

public record AttackReport(
        HeroId attackerId,
        HeroId targetId,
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
        GameId gameId) {}
