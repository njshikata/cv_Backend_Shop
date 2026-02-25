package backend.example.backend.repository;


import backend.example.backend.ENUMS.TransactionType;
import backend.example.backend.entity.SellerWallet;
import backend.example.backend.entity.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long> {

    List<WalletTransaction> findByWallet(SellerWallet wallet);

    List<WalletTransaction> findByType(TransactionType type);
}

