package jeuderole.hero.domain;

import java.util.Objects;

public class Hero {

    private final HeroId id;
    private final PlayerId playerId;
    private final HeroName name;
    private final HeroClass heroClass;
    private final Level level;
    private final ExperiencePoints experiencePoints;
    private final Health health;
    private final MagicPoints magicPoints;

    public Hero(
            HeroId id,
            PlayerId playerId,
            HeroName name,
            HeroClass heroClass,
            Level level,
            ExperiencePoints experiencePoints,
            Health health,
            MagicPoints magicPoints) {
        this.id = Objects.requireNonNull(id);
        this.playerId = Objects.requireNonNull(playerId);
        this.name = Objects.requireNonNull(name);
        this.heroClass = Objects.requireNonNull(heroClass);
        this.level = Objects.requireNonNull(level);
        this.experiencePoints = Objects.requireNonNull(experiencePoints);
        this.health = Objects.requireNonNull(health);
        this.magicPoints = Objects.requireNonNull(magicPoints);
    }

    public boolean isOwnedBy(PlayerId player) {
        return playerId.equals(player);
    }

    public HeroId id() {
        return id;
    }

    public PlayerId playerId() {
        return playerId;
    }

    public HeroName name() {
        return name;
    }

    public HeroClass heroClass() {
        return heroClass;
    }

    public Level level() {
        return level;
    }

    public ExperiencePoints experiencePoints() {
        return experiencePoints;
    }

    public Health health() {
        return health;
    }

    public MagicPoints magicPoints() {
        return magicPoints;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Hero hero && id.equals(hero.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
