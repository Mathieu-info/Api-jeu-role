package jeuderole.hero.domain;

import java.util.Objects;

/**
 * DOMAINE — ENTITÉ et RACINE D'AGRÉGAT : le héros d'un joueur.
 *
 * <p>Défini par son IDENTITÉ (equals/hashCode sur l'id seulement). Toujours VALIDE : construit
 * uniquement à partir d'objets-valeurs déjà validés. Aucun setter.
 *
 * <p>Un seul constructeur, utilisé pour la CRÉATION (HeroFactory, nouvelle identité) et la
 * RÉHYDRATATION (HeroPersistenceMapper, identité d'origine).
 *
 * <p>Tell, Don't Ask : les accesseurs servent à TRADUIRE ; toute décision métier est une méthode du
 * héros (isOwnedBy...). Les futurs comportements (gagner de l'expérience, monter de niveau, subir
 * des dégâts) s'ajouteront ici, en retournant de NOUVEAUX objets-valeurs.
 */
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

    /** Comportement métier : ce héros appartient-il à ce joueur ? */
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
