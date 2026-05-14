package vendingsApi.api.DTO;

import java.math.BigDecimal;

public record ProductResponse(
        Long id, String name, String description, BigDecimal price,
        Integer quantityInStock, Integer minStockThreshold, Double salesTendency
) {}