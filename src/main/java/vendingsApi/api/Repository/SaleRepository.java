package vendingsApi.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vendingsApi.api.Entity.Sale;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByVendingMachine_Id(Long vendingMachineId);
    List<Sale> findBySaleDateTimeBetween(LocalDateTime start, LocalDateTime end);
}