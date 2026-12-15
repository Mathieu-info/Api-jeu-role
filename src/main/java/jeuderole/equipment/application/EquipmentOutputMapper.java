package jeuderole.equipment.application;

import jeuderole.equipment.domain.DiceRoll;
import jeuderole.equipment.domain.Equipment;

public class EquipmentOutputMapper {

    public EquipmentOutput toOutput(Equipment equipment) {
        return switch (equipment) {
            case Equipment.Weapon weapon ->
                    new EquipmentOutput(
                            weapon.id().value(),
                            weapon.name(),
                            "WEAPON",
                            dice(weapon.damage()),
                            weapon.ability().name(),
                            null,
                            null,
                            null);
            case Equipment.Armor armor ->
                    new EquipmentOutput(
                            armor.id().value(),
                            armor.name(),
                            "ARMOR",
                            null,
                            armor.ability() == null ? null : armor.ability().name(),
                            armor.category().name(),
                            armor.baseArmorClass(),
                            null);
            case Equipment.Potion potion ->
                    new EquipmentOutput(
                            potion.id().value(),
                            potion.name(),
                            "POTION",
                            null,
                            null,
                            null,
                            null,
                            dice(potion.healing()));
        };
    }

    private DiceOutput dice(DiceRoll roll) {
        return new DiceOutput(roll.count(), roll.sides(), roll.bonus());
    }
}
