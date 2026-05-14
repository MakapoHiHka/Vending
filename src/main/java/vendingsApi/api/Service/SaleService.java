package vendingsApi.api.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vendingsApi.api.DTO.SaleRequest;
import vendingsApi.api.DTO.SaleResponse;
import vendingsApi.api.Entity.Product;
import vendingsApi.api.Entity.Sale;
import vendingsApi.api.Entity.VendingMachine;
import vendingsApi.api.Repository.ProductRepository;
import vendingsApi.api.Repository.SaleRepository;
import vendingsApi.api.Repository.VendingMachineRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SaleService {
    private final SaleRepository repo;
    private final VendingMachineRepository vmRepo;
    private final ProductRepository prodRepo;

    public List<SaleResponse> findAll() { return repo.findAll().stream().map(this::toResponse).collect(Collectors.toList()); }
    public SaleResponse findById(Long id) {
        return toResponse(repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Продажа не найдена")));
    }

    @Transactional
    public SaleResponse create(SaleRequest req) {
        VendingMachine vm = vmRepo.findById(req.vendingMachineId())
                .orElseThrow(() -> new IllegalArgumentException("Аппарат не найден"));
        Product prod = prodRepo.findById(req.productId())
                .orElseThrow(() -> new IllegalArgumentException("Товар не найден"));

        Sale entity = new Sale();
        entity.setVendingMachine(vm); entity.setProduct(prod); entity.setQuantity(req.quantity());
        entity.setTotalAmount(req.totalAmount());
        entity.setSaleDateTime(req.saleDateTime() != null ? req.saleDateTime() : LocalDateTime.now());
        entity.setPaymentMethod(req.paymentMethod());

        // 1.d: Обновляем совокупный доход аппарата
        vm.setTotalIncome(vm.getTotalIncome().add(req.totalAmount()));
        vmRepo.save(vm);

        return toResponse(repo.save(entity));
    }

    @Transactional
    public SaleResponse update(Long id, SaleRequest req) {
        throw new UnsupportedOperationException("Обновление продаж не предусмотрено бизнес-логикой");
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new IllegalArgumentException("Продажа не найдена для удаления");
        repo.deleteById(id);
    }

    private SaleResponse toResponse(Sale e) {
        return new SaleResponse(e.getId(), e.getVendingMachine().getId(), e.getProduct().getId(),
                e.getQuantity(), e.getTotalAmount(), e.getSaleDateTime(), e.getPaymentMethod());
    }
}