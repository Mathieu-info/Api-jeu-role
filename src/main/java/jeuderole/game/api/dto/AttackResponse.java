package jeuderole.game.api.dto;

public record AttackResponse(
        String attackerId,
        String targetId,
        int roll,
        int attackTotal,
        int targetArmorClass,
        String outcome,
        int damage,
        GameResponse.HitPoints targetHitPoints,
        boolean targetDefeated,
        int experienceGained,
        Item itemGained,
        String gameState) {

    public record Item(String id, String name) {}
}
