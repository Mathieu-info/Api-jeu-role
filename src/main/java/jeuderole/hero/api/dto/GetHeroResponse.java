package jeuderole.hero.api.dto;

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
