package backend.example.backend.entity;

import backend.example.backend.ENUMS.WithdrawStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * WithdrawRequest entity
 * Seller tạo yêu cầu rút tiền.
 * Admin sẽ duyệt hoặc từ chối.
 */
@Entity
@Table(name = "withdraw_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WithdrawRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private String bankAccount;

    private String bankName;

    @Enumerated(EnumType.STRING)
    private WithdrawStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_id")
    private Shop shop;

    private LocalDateTime requestedAt;
}

