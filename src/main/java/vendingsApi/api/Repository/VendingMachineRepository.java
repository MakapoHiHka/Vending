package vendingsApi.api.Repository;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vendingsApi.api.Entity.VendingMachine;
import vendingsApi.api.Enums.MachineStatus;
import java.util.List;
import java.util.Optional;

@Repository
public interface VendingMachineRepository extends JpaRepository<VendingMachine, Long> {
    Optional<VendingMachine> findBySerialNumber(String serialNumber);
    Optional<VendingMachine> findByInventoryNumber(String inventoryNumber);
    List<VendingMachine> findByStatus(MachineStatus status);

    boolean existsBySerialNumber(@NotBlank(message = "Серийный номер обязателен") String s);
    boolean existsBySerialNumberAndIdNot(@NotBlank(message = "Серийный номер обязателен") String s, Long currentId);
    boolean existsByInventoryNumber(@NotBlank(message = "Инвентарный номер обязателен") String s);
    boolean existsByInventoryNumberAndIdNot(@NotBlank(message = "Инвентарный номер обязателен") String s, Long currentId);
}