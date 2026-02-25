package backend.example.backend.repository;

import backend.example.backend.ENUMS.WithdrawStatus;
import backend.example.backend.entity.Shop;
import backend.example.backend.entity.WithdrawRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WithdrawRequestRepository extends JpaRepository<WithdrawRequest, Long> {

    List<WithdrawRequest> findByShop(Shop shop);

    List<WithdrawRequest> findByStatus(WithdrawStatus status);
}

