package backend.example.backend.repository;

import backend.example.backend.entity.Shop;
import backend.example.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShopRepository extends JpaRepository<Shop, Long> {

    List<Shop> findByOwner(User owner);

    List<Shop> findByIsApproved(Boolean isApproved);

    List<Shop> findByIsActive(Boolean isActive);
}

