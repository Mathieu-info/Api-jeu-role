package jeuderole.equipment.domain;


public sealed interface Equipment permits Equipment.Weapon, Equipment.Armor, Equipment.Potion {

    EquipmentId id();

    String name();

    record Weapon(EquipmentId id, String name, DiceRoll damage, AbilityKind ability)
            implements Equipment {}

    record Armor(
            EquipmentId id,
            String name,
            ArmorCategory category,
            int baseArmorClass,
            AbilityKind ability)
            implements Equipment {}

    record Potion(EquipmentId id, String name, DiceRoll healing) implements Equipment {}
}
