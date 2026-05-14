package vendingsApi.api.DTO;

import java.time.LocalDate;

public record MaintenanceResponse(
        Long id, Long vendingMachineId, LocalDate maintenanceDate,
        String workDescription, String issues, String executor
) {}