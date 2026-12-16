package jeuderole.lobby.api.dto;

import jakarta.validation.constraints.NotNull;

public record SelectHeroRequest(@NotNull String heroId) {}
