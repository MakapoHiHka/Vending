package vendingsApi.api.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import vendingsApi.api.Enums.CountryOfOrigin;
import vendingsApi.api.Enums.MachineStatus;
import vendingsApi.api.Enums.PaymentType;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter(AccessLevel.PUBLIC)
@Setter(AccessLevel.PUBLIC)
@Table(name = "vending_machines")
public class VendingMachine {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 1.a Местоположение */
    @Column(nullable = false)
    @NotBlank(message = "Местоположение аппарата обязательно")
    private String location;

    /** 1.b Модель аппарата */
    @Column(nullable = false)
    @NotBlank(message = "Модель аппарата обязательна")
    private String model;

    /** 1.c Тип оплаты */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Тип оплаты обязателен")
    private PaymentType type;

    /** 1.d Совокупный доход */
    @Column(nullable = false, precision = 10, scale = 2)
    @DecimalMin(value = "0.00", message = "Доход не может быть отрицательным")
    private BigDecimal totalIncome = BigDecimal.ZERO;

    /** 1.e Серийный номер (уникальный) */
    @Column(nullable = false, unique = true)
    @NotBlank(message = "Серийный номер обязателен")
    private String serialNumber;

    /** 1.f Инвентарный номер (уникальный) */
    @Column(nullable = false, unique = true)
    @NotBlank(message = "Инвентарный номер обязателен")
    private String inventoryNumber;

    /** 1.g Фирма-изготовитель */
    @Column(nullable = false)
    @NotBlank(message = "Фирма-изготовитель обязательна")
    private String manufacturer;

    /** 1.h Дата изготовления */
    @Column(nullable = false)
    @PastOrPresent(message = "Дата изготовления не может быть в будущем")
    private LocalDate manufactureDate;

    /** 1.i Дата ввода в эксплуатацию */
    @Column(nullable = false)
    private LocalDate commissioningDate;

    /** 1.j Дата последней поверки */
    @Column
    private LocalDate lastVerificationDate;

    /** 1.k Межповерочный интервал (мес.) */
    @Column(nullable = false)
    @Min(value = 1, message = "Интервал должен быть не менее 1 месяца")
    private Integer verificationIntervalMonths;

    /** 1.l Ресурс ТА в часах */
    @Column(nullable = false)
    @Positive(message = "Ресурс аппарата должен быть положительным числом")
    private Long resourceHours;

    /** 1.m Дата следующего обслуживания */
    @Column
    @Future(message = "Дата следующего обслуживания должна быть в будущем")
    private LocalDate nextMaintenanceDate;

    /** 1.n Время обслуживания (1-20 часов) */
    @Column(nullable = false)
    @Min(value = 1, message = "Минимальное время обслуживания: 1 час")
    @Max(value = 20, message = "Максимальное время обслуживания: 20 часов")
    private Integer maintenanceDurationHours;

    /** 1.o Статус */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Статус аппарата обязателен")
    private MachineStatus status;

    /** 1.p Страна производства */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Страна производства обязательна")
    private CountryOfOrigin countryOfOrigin;

    /** 1.q Дата инвентаризации */
    @Column(nullable = false)
    private LocalDate inventoryDate;

    /** 1.r Сотрудник, проводивший последнюю поверку */
    @Column(nullable = false)
    @NotBlank(message = "ФИО проверяющего сотрудника обязательно")
    private String lastVerifiedByEmployee;

    // === КАСТОМНАЯ ВАЛИДАЦИЯ ДАТ (реализация сложных ограничений ТЗ) ===

    /** 1.i Дата ввода не раньше даты изготовления и не позже текущей даты */
    @AssertTrue(message = "Дата ввода в эксплуатацию должна быть >= даты изготовления и <= текущей даты")
    private boolean isCommissioningDateValid() {
        if (commissioningDate == null || manufactureDate == null) return true; // валидация сработает в @NotNull
        LocalDate today = LocalDate.now();
        return !commissioningDate.isBefore(manufactureDate) && !commissioningDate.isAfter(today);
    }

    /** 1.j Дата поверки не раньше даты изготовления и не позже текущей даты */
    @AssertTrue(message = "Дата последней поверки должна быть >= даты изготовления и <= текущей даты")
    private boolean isVerificationDateValid() {
        if (lastVerificationDate == null || manufactureDate == null) return true;
        LocalDate today = LocalDate.now();
        return !lastVerificationDate.isBefore(manufactureDate) && !lastVerificationDate.isAfter(today);
    }

    /** 1.q Дата инвентаризации не раньше даты изготовления и не позже текущей даты */
    @AssertTrue(message = "Дата инвентаризации должна быть >= даты изготовления и <= текущей даты")
    private boolean isInventoryDateValid() {
        if (inventoryDate == null || manufactureDate == null) return true;
        LocalDate today = LocalDate.now();
        return !inventoryDate.isBefore(manufactureDate) && !inventoryDate.isAfter(today);
    }
}