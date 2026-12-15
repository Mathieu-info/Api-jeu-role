package jeuderole.equipment.domain.exception;

import jeuderole.equipment.domain.EquipmentId;

public class EquipmentNotFoundException extends EquipmentException {

    public EquipmentNotFoundException(EquipmentId id) {
        super("L'équipement « " + id.value() + " » n'existe pas dans le catalogue.");
    }
}
