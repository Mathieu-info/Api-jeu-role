package jeuderole.hero.api.dto;

import jakarta.validation.constraints.NotNull;

/**
 * API — DTO de la requête : EXACTEMENT le JSON reçu.
 *
 * <pre>
 * { "name": "Aragorn", "heroClass": "Guerrier" }
 * </pre>
 *
 * <p>Le schéma vérifie seulement que les champs sont PRÉSENTS (400 sinon). Que le nom soit valide
 * ou que la classe existe est une règle d'affaires : c'est le domaine (422).
 */
public record CreateHeroRequest(@NotNull String name, @NotNull String heroClass) {}
