package jeuderole.game.domain;

public record HeroView(
        HeroId id, String name, PlayerId playerId, int level, int currentHitPoints, int maxHitPoints) {}
