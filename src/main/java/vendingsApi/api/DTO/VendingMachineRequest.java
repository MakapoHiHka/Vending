package vendingsApi.api.DTO;

import jakarta.validation.constraints.*;
import vendingsApi.api.Enums.CountryOfOrigin;
import vendingsApi.api.Enums.MachineStatus;
import vendingsApi.api.Enums.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VendingMachineRequest(
        @NotBlank(message = "Местоположение обязательно") String location,
        @NotBlank(message = "Модель обязательна") String model,
        @NotNull(message = "Тип оплаты обязателен") PaymentType type,
        @DecimalMin(value = "0.00", message = "Доход не может быть отрицательным") BigDecimal totalIncome,
        @NotBlank(message = "Серийный номер обязателен") String serialNumber,
        @NotBlank(message = "Инвентарный номер обязателен") String inventoryNumber,
        @NotBlank(message = "Фирма-изготовитель обязательна") String manufacturer,
        @NotNull(message = "Дата изготовления обязательна") @PastOrPresent LocalDate manufactureDate,
        @NotNull(message = "Дата ввода обязательна") LocalDate commissioningDate,
        LocalDate lastVerificationDate,
        @NotNull(message = "Интервал поверки обязателен") @Min(value = 1) Integer verificationIntervalMonths,
        @NotNull(message = "Ресурс обязателен") @Positive Long resourceHours,
        @Future(message = "Дата следующего обслуживания должна быть в будущем") LocalDate nextMaintenanceDate,
        @NotNull(message = "Время обслуживания обязательно") @Min(1) @Max(20) Integer maintenanceDurationHours,
        @NotNull(message = "Статус обязателен") MachineStatus status,
        @NotNull(message = "Страна производства обязательна") CountryOfOrigin countryOfOrigin,
        @NotNull(message = "Дата инвентаризации обязательна") LocalDate inventoryDate,
        @NotBlank(message = "ФИО проверяющего обязательно") String lastVerifiedByEmployee
) {}