package vendingsApi.api.DTO;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record MaintenanceRequest(
        @NotNull(message = "ID аппарата обязателен") Long vendingMachineId,
        @NotNull(message = "Дата обслуживания обязательна") @PastOrPresent LocalDate maintenanceDate,
        @NotBlank(message = "Описание работ обязательно") String workDescription,
        String issues,
        @NotBlank(message = "ФИО исполнителя обязательно") String executor
) {}