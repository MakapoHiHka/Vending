package vendingsApi.api.DTO;

import vendingsApi.api.Enums.CountryOfOrigin;
import vendingsApi.api.Enums.MachineStatus;
import vendingsApi.api.Enums.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VendingMachineResponse(
        Long id, String location, String model, PaymentType type, BigDecimal totalIncome,
        String serialNumber, String inventoryNumber, String manufacturer, LocalDate manufactureDate,
        LocalDate commissioningDate, LocalDate lastVerificationDate, Integer verificationIntervalMonths,
        Long resourceHours, LocalDate nextMaintenanceDate, Integer maintenanceDurationHours,
        MachineStatus status, CountryOfOrigin countryOfOrigin, LocalDate inventoryDate, String lastVerifiedByEmployee
) {}