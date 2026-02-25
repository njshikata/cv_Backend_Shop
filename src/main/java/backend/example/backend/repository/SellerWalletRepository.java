package backend.example.backend.repository;


import backend.example.backend.entity.SellerWallet;
import backend.example.backend.entity.Shop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SellerWalletRepository extends JpaRepository<SellerWallet, Long> {

    Optional<SellerWallet> findByShop(Shop shop);
}

