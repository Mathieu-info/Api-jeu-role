package jeuderole.game.api.dto;

import jakarta.validation.constraints.NotNull;

public record AttackRequest(@NotNull String targetHeroId) {}
