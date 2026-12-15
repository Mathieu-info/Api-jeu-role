package jeuderole.player.infrastructure;

public record PlayerPersistenceModel(String id, String pseudonym, String email, String passwordHash) {}
