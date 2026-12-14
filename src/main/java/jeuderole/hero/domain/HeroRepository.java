package jeuderole.hero.domain;


public interface HeroRepository {

    void save(Hero hero);

    Hero fetchById(HeroId id);

    boolean existsByName(HeroName name);
}
