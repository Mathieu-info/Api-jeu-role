package jeuderole.equipment.domain;

import java.util.List;

public interface EquipmentRepository {

    List<Equipment> fetchAll();

    Equipment fetchById(EquipmentId id);
}
