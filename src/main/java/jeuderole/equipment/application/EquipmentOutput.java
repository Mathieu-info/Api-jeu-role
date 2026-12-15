package jeuderole.equipment.application;


public record EquipmentOutput(
        String id,
        String name,
        String type,
        DiceOutput damage,
        String ability,
        String category,
        Integer baseArmorClass,
        DiceOutput healing) {}
