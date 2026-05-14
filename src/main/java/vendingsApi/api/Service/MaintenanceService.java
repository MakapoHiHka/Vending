package vendingsApi.api.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vendingsApi.api.DTO.MaintenanceRequest;
import vendingsApi.api.DTO.MaintenanceResponse;
import vendingsApi.api.Entity.Maintenance;
import vendingsApi.api.Entity.VendingMachine;
import vendingsApi.api.Repository.MaintenanceRepository;
import vendingsApi.api.Repository.VendingMachineRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor @Transactional(readOnly = true)
public class MaintenanceService {
    private final MaintenanceRepository repo;
    private final VendingMachineRepository vmRepo;
    public List<MaintenanceResponse> findAll() { return repo.findAll().stream().map(this::toResp).collect(Collectors.toList()); }
    public MaintenanceResponse findById(Long id) { return toResp(repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Запись не найдена"))); }
    @Transactional public MaintenanceResponse create(MaintenanceRequest r) {
        VendingMachine vm = vmRepo.findById(r.vendingMachineId()).orElseThrow(() -> new IllegalArgumentException("Аппарат не найден"));
        Maintenance e = new Maintenance(); e.setVendingMachine(vm); e.setMaintenanceDate(r.maintenanceDate());
        e.setWorkDescription(r.workDescription()); e.setIssues(r.issues()); e.setExecutor(r.executor());
        return toResp(repo.save(e));
    }
    @Transactional public MaintenanceResponse update(Long id, MaintenanceRequest r) {
        Maintenance e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Запись не найдена"));
        e.setMaintenanceDate(r.maintenanceDate()); e.setWorkDescription(r.workDescription());
        e.setIssues(r.issues()); e.setExecutor(r.executor()); return toResp(repo.save(e));
    }
    @Transactional public void delete(Long id) { repo.deleteById(id); }
    private MaintenanceResponse toResp(Maintenance e) { return new MaintenanceResponse(e.getId(), e.getVendingMachine().getId(), e.getMaintenanceDate(), e.getWorkDescription(), e.getIssues(), e.getExecutor()); }
}