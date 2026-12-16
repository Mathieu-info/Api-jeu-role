package jeuderole.lobby.application;

public record SelectHeroCommand(String lobbyId, String playerId, String requesterId, String heroId) {}
