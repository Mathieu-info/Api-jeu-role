package jeuderole.hero.domain;

import java.util.Arrays;
import java.util.List;
import jeuderole.hero.domain.exception.InvalidHeroClassException;

public enum HeroClass {
    GUERRIER("Guerrier", 12, 0, "Force", List.of("Épée longue", "Armure de mailles")),
    RODEUR("Rôdeur", 10, 0, "Dextérité", List.of("Arc", "Armure de cuir")),
    MAGE("Mage", 6, 10, "Intelligence", List.of("Bâton")),
    CLERC("Clerc", 10, 8, "Sagesse", List.of("Masse", "Armure de mailles"));

    private final String label;
    private final int baseHealth;
    private final int baseMagic;
    private final String aptitude;
    private final List<String> equipment;

    HeroClass(String label, int baseHealth, int baseMagic, String aptitude, List<String> equipment) {
        this.label = label;
        this.baseHealth = baseHealth;
        this.baseMagic = baseMagic;
        this.aptitude = aptitude;
        this.equipment = equipment;
    }

    public static HeroClass fromLabel(String label) {
        return Arrays.stream(values())
                .filter(heroClass -> heroClass.label.equals(label))
                .findFirst()
                .orElseThrow(() -> new InvalidHeroClassException(label, labels()));
    }

    public static List<String> labels() {
        return Arrays.stream(values()).map(HeroClass::label).toList();
    }

    public String label() {
        return label;
    }

    public int baseHealth() {
        return baseHealth;
    }

    public int baseMagic() {
        return baseMagic;
    }

    public String aptitude() {
        return aptitude;
    }

    public List<String> equipment() {
        return equipment;
    }
}
