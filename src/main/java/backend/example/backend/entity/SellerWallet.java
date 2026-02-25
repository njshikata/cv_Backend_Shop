package backend.example.backend.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * SellerWallet entity
 * Ví tiền của Shop.
 * Tiền sẽ được cộng vào đây khi Order COMPLETED.
 */
@Entity
@Table(name = "seller_wallets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerWallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double balance = 0.0;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_id")
    private Shop shop;
}

