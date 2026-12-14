package jeuderole.hero.api.dto;

import jakarta.validation.constraints.NotNull;


public record CreateHeroRequest(@NotNull String name, @NotNull String heroClass) {}
