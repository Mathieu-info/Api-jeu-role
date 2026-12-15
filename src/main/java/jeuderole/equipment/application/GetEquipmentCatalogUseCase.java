package jeuderole.equipment.application;

import java.util.List;
import jeuderole.equipment.domain.EquipmentRepository;

public class GetEquipmentCatalogUseCase {

    private final EquipmentRepository equipmentRepository;
    private final EquipmentOutputMapper outputMapper;

    public GetEquipmentCatalogUseCase(
            EquipmentRepository equipmentRepository, EquipmentOutputMapper outputMapper) {
        this.equipmentRepository = equipmentRepository;
        this.outputMapper = outputMapper;
    }

    public List<EquipmentOutput> execute() {
        return equipmentRepository.fetchAll().stream().map(outputMapper::toOutput).toList();
    }
}
