package jeuderole.equipment.api;

import jeuderole.equipment.api.dto.EquipmentResponse;
import jeuderole.equipment.application.DiceOutput;
import jeuderole.equipment.application.EquipmentOutput;

public class EquipmentResponseMapper {

    public EquipmentResponse toResponse(EquipmentOutput equipment) {
        return switch (equipment.type()) {
            case "WEAPON" ->
                    new EquipmentResponse.Weapon(
                            equipment.id(),
                            equipment.name(),
                            equipment.type(),
                            format(equipment.damage()),
                            equipment.ability());
            case "ARMOR" ->
                    new EquipmentResponse.Armor(
                            equipment.id(),
                            equipment.name(),
                            equipment.type(),
                            equipment.category(),
                            equipment.baseArmorClass(),
                            equipment.ability());
            default ->
                    new EquipmentResponse.Potion(
                            equipment.id(),
                            equipment.name(),
                            equipment.type(),
                            format(equipment.healing()));
        };
    }

    private String format(DiceOutput dice) {
        String text = dice.count() + "d" + dice.sides();
        return dice.bonus() == 0 ? text : text + " + " + dice.bonus();
    }
}
