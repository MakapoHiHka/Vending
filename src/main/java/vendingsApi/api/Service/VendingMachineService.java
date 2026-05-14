package vendingsApi.api.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vendingsApi.api.DTO.VendingMachineRequest;
import vendingsApi.api.DTO.VendingMachineResponse;
import vendingsApi.api.Entity.VendingMachine;
import vendingsApi.api.Repository.VendingMachineRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VendingMachineService {
    private final VendingMachineRepository repo;

    public List<VendingMachineResponse> findAll() {
        return repo.findAll().stream().map((VendingMachine e) -> toResponse(e)).collect(Collectors.toList());
    }

    public VendingMachineResponse findById(Long id) {
        return toResponse(repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Аппарат не найден с ID: " + id)));
    }

    @Transactional
    public VendingMachineResponse create(VendingMachineRequest req) {
        validate(req, null);
        VendingMachine entity = toEntity(req);
        return toResponse(repo.save(entity));
    }

    @Transactional
    public VendingMachineResponse update(Long id, VendingMachineRequest req) {
        validate(req, id); // при обновлении исключаем текущий ID из проверки уникальности
        VendingMachine entity = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Аппарат не найден с ID: " + id));
        updateEntity(entity, req);
        return toResponse(repo.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new IllegalArgumentException("Аппарат не найден для удаления");
        repo.deleteById(id);
    }

    // 🔍 Бизнес-валидация (требования ТЗ 1.e, 1.f, 1.i, 1.j, 1.m, 1.q)
    private void validate(VendingMachineRequest req, Long currentId) {
        LocalDate now = LocalDate.now();

        // 1.e & 1.f: Уникальность
        if (req.serialNumber() != null && (currentId == null ?
                repo.existsBySerialNumber(req.serialNumber()) :
                repo.existsBySerialNumberAndIdNot(req.serialNumber(), currentId)))
            throw new IllegalArgumentException("ТА с таким серийным номером уже существует");

        if (req.inventoryNumber() != null && (currentId == null ?
                repo.existsByInventoryNumber(req.inventoryNumber()) :
                repo.existsByInventoryNumberAndIdNot(req.inventoryNumber(), currentId)))
            throw new IllegalArgumentException("ТА с таким инвентарным номером уже существует");

        // 1.i: Дата ввода в эксплуатацию
        if (req.commissioningDate().isBefore(req.manufactureDate()))
            throw new IllegalArgumentException("Дата ввода не может быть раньше даты изготовления");
        if (req.commissioningDate().isAfter(now))
            throw new IllegalArgumentException("Дата ввода не может быть в будущем");

        // 1.j: Дата последней поверки
        if (req.lastVerificationDate() != null) {
            if (req.lastVerificationDate().isBefore(req.manufactureDate()))
                throw new IllegalArgumentException("Дата поверки не может быть раньше даты изготовления");
            if (req.lastVerificationDate().isAfter(now))
                throw new IllegalArgumentException("Дата поверки не может быть в будущем");
        }

        // 1.m: Дата следующего обслуживания
        if (req.nextMaintenanceDate() != null && req.nextMaintenanceDate().isBefore(now))
            throw new IllegalArgumentException("Дата следующего обслуживания должна быть в будущем");

        // 1.q: Дата инвентаризации
        if (req.inventoryDate().isBefore(req.manufactureDate()))
            throw new IllegalArgumentException("Дата инвентаризации не может быть раньше даты изготовления");
        if (req.inventoryDate().isAfter(now))
            throw new IllegalArgumentException("Дата инвентаризации не может быть в будущем");
    }

    // Маппинг DTO → Entity
    private VendingMachine toEntity(VendingMachineRequest req) {
        VendingMachine e = new VendingMachine();
        e.setLocation(req.location()); e.setModel(req.model()); e.setType(req.type());
        e.setTotalIncome(req.totalIncome() != null ? req.totalIncome() : java.math.BigDecimal.ZERO);
        e.setSerialNumber(req.serialNumber()); e.setInventoryNumber(req.inventoryNumber());
        e.setManufacturer(req.manufacturer()); e.setManufactureDate(req.manufactureDate());
        e.setCommissioningDate(req.commissioningDate()); e.setLastVerificationDate(req.lastVerificationDate());
        e.setVerificationIntervalMonths(req.verificationIntervalMonths());
        e.setResourceHours(req.resourceHours()); e.setNextMaintenanceDate(req.nextMaintenanceDate());
        e.setMaintenanceDurationHours(req.maintenanceDurationHours());
        e.setStatus(req.status()); e.setCountryOfOrigin(req.countryOfOrigin());
        e.setInventoryDate(req.inventoryDate()); e.setLastVerifiedByEmployee(req.lastVerifiedByEmployee());
        return e;
    }

    private void updateEntity(VendingMachine entity, VendingMachineRequest req) {
        entity.setLocation(req.location()); entity.setModel(req.model()); entity.setType(req.type());
        if(req.totalIncome() != null) entity.setTotalIncome(req.totalIncome());
        entity.setSerialNumber(req.serialNumber()); entity.setInventoryNumber(req.inventoryNumber());
        entity.setManufacturer(req.manufacturer()); entity.setManufactureDate(req.manufactureDate());
        entity.setCommissioningDate(req.commissioningDate()); entity.setLastVerificationDate(req.lastVerificationDate());
        entity.setVerificationIntervalMonths(req.verificationIntervalMonths());
        entity.setResourceHours(req.resourceHours()); entity.setNextMaintenanceDate(req.nextMaintenanceDate());
        entity.setMaintenanceDurationHours(req.maintenanceDurationHours());
        entity.setStatus(req.status()); entity.setCountryOfOrigin(req.countryOfOrigin());
        entity.setInventoryDate(req.inventoryDate()); entity.setLastVerifiedByEmployee(req.lastVerifiedByEmployee());
    }

    private VendingMachineResponse toResponse(VendingMachine e) {
        return new VendingMachineResponse(e.getId(), e.getLocation(), e.getModel(), e.getType(), e.getTotalIncome(),
                e.getSerialNumber(), e.getInventoryNumber(), e.getManufacturer(), e.getManufactureDate(),
                e.getCommissioningDate(), e.getLastVerificationDate(), e.getVerificationIntervalMonths(),
                e.getResourceHours(), e.getNextMaintenanceDate(), e.getMaintenanceDurationHours(),
                e.getStatus(), e.getCountryOfOrigin(), e.getInventoryDate(), e.getLastVerifiedByEmployee());
    }

}