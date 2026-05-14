package vendingsApi.api.DTO;

import jakarta.validation.constraints.*;
import vendingsApi.api.Enums.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SaleRequest(
        @NotNull(message = "ID аппарата обязателен") Long vendingMachineId,
        @NotNull(message = "ID товара обязателен") Long productId,
        @NotNull(message = "Количество обязательно") @Min(1) Integer quantity,
        @NotNull(message = "Сумма продажи обязательна") @Positive BigDecimal totalAmount,
        LocalDateTime saleDateTime, // Если null, сервис подставит LocalDateTime.now()
        @NotNull(message = "Метод оплаты обязателен") PaymentMethod paymentMethod
) {}
