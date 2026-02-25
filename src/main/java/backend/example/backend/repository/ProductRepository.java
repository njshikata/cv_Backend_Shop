package backend.example.backend.repository;

import backend.example.backend.ENUMS.ProductType;
import backend.example.backend.entity.Product;
import backend.example.backend.entity.Shop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByShop(Shop shop);

    List<Product> findByIsApproved(Boolean isApproved);

    List<Product> findByIsHidden(Boolean isHidden);

    List<Product> findByType(ProductType type);
}

