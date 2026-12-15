package jeuderole.equipment.api.dto;

public sealed interface EquipmentResponse
        permits EquipmentResponse.Weapon, EquipmentResponse.Armor, EquipmentResponse.Potion {

    record Weapon(String id, String name, String type, String damageDie, String ability)
            implements EquipmentResponse {}

    record Armor(
            String id,
            String name,
            String type,
            String category,
            int baseArmorClass,
            String ability)
            implements EquipmentResponse {}

    record Potion(String id, String name, String type, String healing)
            implements EquipmentResponse {}
}
