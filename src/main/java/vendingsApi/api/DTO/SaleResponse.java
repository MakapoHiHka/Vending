package vendingsApi.api.DTO;


import vendingsApi.api.Enums.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SaleResponse(
        Long id, Long vendingMachineId, Long productId, Integer quantity,
        BigDecimal totalAmount, LocalDateTime saleDateTime, PaymentMethod paymentMethod
) {}