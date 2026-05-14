package vendingsApi.api.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import vendingsApi.api.Enums.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter(AccessLevel.PUBLIC)
@Setter(AccessLevel.PUBLIC)
@Entity
@Table(name = "sales")
public class Sale {
    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 1.aa Связь с вендинговым аппаратом */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vending_machine_id", nullable = false)
    @NotNull(message = "Привязка к аппарату обязательна")
    private VendingMachine vendingMachine;

    /** 1.ab Связь с товаром */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    @NotNull(message = "Привязка к товару обязательна")
    private Product product;

    /** 1.ac Количество проданных единиц */
    @Column(nullable = false)
    @Min(value = 1, message = "Количество проданного товара должно быть >= 1")
    private Integer quantity;

    /** 1.ad Общая сумма продажи */
    @Column(nullable = false, precision = 10, scale = 2)
    @Positive(message = "Сумма продажи должна быть положительной")
    private BigDecimal totalAmount;

    /** 1.ae Дата и время продажи */
    @Column(nullable = false)
    @PastOrPresent(message = "Дата продажи не может быть в будущем")
    private LocalDateTime saleDateTime;

    /** 1.af Метод оплаты */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Метод оплаты обязателен")
    private PaymentMethod paymentMethod;
}