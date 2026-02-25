package backend.example.backend.entity;

import backend.example.backend.ENUMS.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Order entity
 * Đại diện cho đơn hàng của Buyer.
 * Chứa thông tin tổng tiền, commission và tiền seller nhận.
 */
@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id")
    private User buyer;

    private Double totalAmount;

    private Double commissionAmount;

    private Double sellerReceiveAmount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime createdAt;
}

