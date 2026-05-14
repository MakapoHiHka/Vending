package vendingsApi.api.Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vendingsApi.api.DTO.ProductRequest;
import vendingsApi.api.DTO.ProductResponse;
import vendingsApi.api.Entity.Product;
import vendingsApi.api.Repository.ProductRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor @Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository repo;
    public List<ProductResponse> findAll() { return repo.findAll().stream().map(this::toResp).collect(Collectors.toList()); }
    public ProductResponse findById(Long id) { return toResp(repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Товар не найден"))); }
    @Transactional public ProductResponse create(ProductRequest r) { return toResp(repo.save(toEntity(r))); }
    @Transactional public ProductResponse update(Long id, ProductRequest r) {
        Product e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Товар не найден"));
        e.setName(r.name()); e.setDescription(r.description()); e.setPrice(r.price());
        e.setQuantityInStock(r.quantityInStock()); e.setMinStockThreshold(r.minStockThreshold()); e.setSalesTendency(r.salesTendency());
        return toResp(repo.save(e));
    }
    @Transactional public void delete(Long id) { repo.deleteById(id); }
    private Product toEntity(ProductRequest r) {
        Product e = new Product(); e.setName(r.name()); e.setDescription(r.description()); e.setPrice(r.price());
        e.setQuantityInStock(r.quantityInStock()); e.setMinStockThreshold(r.minStockThreshold()); e.setSalesTendency(r.salesTendency()); return e;
    }
    private ProductResponse toResp(Product e) { return new ProductResponse(e.getId(), e.getName(), e.getDescription(), e.getPrice(), e.getQuantityInStock(), e.getMinStockThreshold(), e.getSalesTendency()); }
}