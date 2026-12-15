package jeuderole.equipment;

import jeuderole.equipment.api.EquipmentExceptionMapper;
import jeuderole.equipment.api.EquipmentResource;
import jeuderole.equipment.api.EquipmentResponseMapper;
import jeuderole.equipment.application.EquipmentOutputMapper;
import jeuderole.equipment.application.GetEquipmentCatalogUseCase;
import jeuderole.equipment.application.GetEquipmentUseCase;
import jeuderole.equipment.domain.EquipmentRepository;
import jeuderole.equipment.infrastructure.InMemoryEquipmentRepository;
import jeuderole.equipment.infrastructure.StandardEquipment;
import org.glassfish.jersey.server.ResourceConfig;

public class EquipmentInstaller {

    private final EquipmentRepository equipmentRepository;
    private final EquipmentOutputMapper outputMapper = new EquipmentOutputMapper();
    private final GetEquipmentUseCase getEquipmentUseCase;

    public EquipmentInstaller() {
        // Le repository est rempli au démarrage avec le catalogue standard (story E1).
        this.equipmentRepository = new InMemoryEquipmentRepository(StandardEquipment.all());
        this.getEquipmentUseCase = new GetEquipmentUseCase(equipmentRepository, outputMapper);
    }

    public void install(ResourceConfig resourceConfig) {
        resourceConfig.register(
                new EquipmentResource(
                        new GetEquipmentCatalogUseCase(equipmentRepository, outputMapper),
                        getEquipmentUseCase,
                        new EquipmentResponseMapper()));
        resourceConfig.register(new EquipmentExceptionMapper());
    }

    public GetEquipmentUseCase getEquipmentUseCase() {
        return getEquipmentUseCase;
    }
}
