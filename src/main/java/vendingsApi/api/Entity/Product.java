package vendingsApi.api.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter(AccessLevel.PUBLIC)
@Setter(AccessLevel.PUBLIC)
@Entity
@Table(name = "products")
public class Product {
    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 1.t Название товара */
    @Column(nullable = false)
    @NotBlank(message = "Название товара обязательно")
    private String name;

    /** 1.u Описание */
    @Column(length = 1000)
    private String description;

    /** 1.v Цена */
    @Column(nullable = false, precision = 8, scale = 2)
    @Positive(message = "Цена должна быть положительной") // :)
    private BigDecimal price;

    /** 1.w Количество в наличии */
    @Column(nullable = false)
    @Min(value = 0, message = "Количество не может быть отрицательным")
    private Integer quantityInStock;

    /** 1.x Минимальный запас */
    @Column(nullable = false)
    @Min(value = 0, message = "Порог пополнения не может быть отрицательным")
    private Integer minStockThreshold;

    /** 1.y Склонность к продажам (средние продажи в день) */
    @Column(nullable = false)
    @Min(value = 0, message = "Продажи в день не могут быть отрицательными")
    private Double salesTendency;
}
