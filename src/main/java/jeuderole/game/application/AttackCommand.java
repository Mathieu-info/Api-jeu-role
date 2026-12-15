package jeuderole.game.application;

public record AttackCommand(String playerId, String attackerId, String targetHeroId) {}
