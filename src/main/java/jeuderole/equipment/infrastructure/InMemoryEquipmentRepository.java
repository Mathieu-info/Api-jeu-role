package jeuderole.equipment.infrastructure;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jeuderole.equipment.domain.Equipment;
import jeuderole.equipment.domain.EquipmentId;
import jeuderole.equipment.domain.EquipmentRepository;
import jeuderole.equipment.domain.exception.EquipmentNotFoundException;


public class InMemoryEquipmentRepository implements EquipmentRepository {

    private final Map<String, Equipment> catalog = new LinkedHashMap<>();

    public InMemoryEquipmentRepository(List<Equipment> equipment) {
        equipment.forEach(item -> catalog.put(item.id().value(), item));
    }

    @Override
    public List<Equipment> fetchAll() {
        return List.copyOf(catalog.values());
    }

    @Override
    public Equipment fetchById(EquipmentId id) {
        Equipment equipment = catalog.get(id.value());
        if (equipment == null) {
            throw new EquipmentNotFoundException(id);
        }
        return equipment;
    }
}
