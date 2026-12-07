package jeuderole.hero.api.dto;

/**
 * API — DTO de la réponse : EXACTEMENT le JSON renvoyé.
 *
 * <pre>
 * {
 *   "id": "5f1c...", "name": "Aragorn", "heroClass": "Guerrier",
 *   "level": 1, "experiencePoints": 0,
 *   "health": { "current": 12, "max": 12 },
 *   "magic":  { "current": 0,  "max": 0 }
 * }
 * </pre>
 */
public record GetHeroResponse(
        String id,
        String name,
        String heroClass,
        int level,
        int experiencePoints,
        Points health,
        Points magic) {

    public record Points(int current, int max) {}
}
