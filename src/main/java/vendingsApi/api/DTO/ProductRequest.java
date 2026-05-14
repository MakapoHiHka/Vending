package vendingsApi.api.DTO;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "Название обязательно") String name,
        String description,
        @NotNull(message = "Цена обязательна") @Positive BigDecimal price,
        @NotNull(message = "Количество обязательно") @Min(0) Integer quantityInStock,
        @NotNull(message = "Минимальный запас обязателен") @Min(0) Integer minStockThreshold,
        @NotNull(message = "Продажи в день обязательны") @Min(0) Double salesTendency
) {}