package vendingsApi.api.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter(AccessLevel.PUBLIC)
@Setter(AccessLevel.PUBLIC)
@Entity
@Table(name = "maintenance_logs")
public class Maintenance {
    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 1.al Связь с вендинговым аппаратом */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vending_machine_id", nullable = false)
    @NotNull(message = "Привязка к аппарату обязательна")
    private VendingMachine vendingMachine;

    /** 1.am Дата обслуживания */
    @Column(nullable = false)
    @PastOrPresent(message = "Дата обслуживания не может быть в будущем")
    private LocalDate maintenanceDate;

    /** 1.an Описание работы */
    @Column(nullable = false, length = 2000)
    @NotBlank(message = "Описание выполненных работ обязательно")
    private String workDescription;

    /** 1.ao Выявленные проблемы */
    @Column(length = 1000)
    private String issues;

    /** 1.ap Исполнитель */
    @Column(nullable = false)
    @NotBlank(message = "ФИО исполнителя обязательно")
    private String executor;
}