package jeuderole.equipment.application;

import jeuderole.equipment.domain.EquipmentId;
import jeuderole.equipment.domain.EquipmentRepository;

/**
 * APPLICATION — use case E2 "Consulter un équipement". Il est aussi l'API PUBLIQUE que le module
 * héros utilise (via un adaptateur) pour connaître un équipement.
 */
public class GetEquipmentUseCase {

    private final EquipmentRepository equipmentRepository;
    private final EquipmentOutputMapper outputMapper;

    public GetEquipmentUseCase(
            EquipmentRepository equipmentRepository, EquipmentOutputMapper outputMapper) {
        this.equipmentRepository = equipmentRepository;
        this.outputMapper = outputMapper;
    }

    public EquipmentOutput execute(GetEquipmentQuery query) {
        // fetchById lance EquipmentNotFoundException si absent (ÉTAPE E-2).
        return outputMapper.toOutput(equipmentRepository.fetchById(new EquipmentId(query.equipmentId())));
    }
}
