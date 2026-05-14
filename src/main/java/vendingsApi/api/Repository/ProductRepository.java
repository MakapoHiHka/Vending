package vendingsApi.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vendingsApi.api.Entity.Product;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByName(String name);
    // Поиск товаров, требующих пополнения
    List<Product> findByQuantityInStockLessThanEqual(Integer threshold);
}