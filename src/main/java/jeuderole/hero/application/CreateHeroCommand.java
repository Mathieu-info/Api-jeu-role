package jeuderole.hero.application;

public record CreateHeroCommand(String playerId, String name, String heroClass) {}
