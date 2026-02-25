package backend.example.backend.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * CommissionSetting entity
 * Lưu cấu hình % hoa hồng mà Admin áp dụng cho hệ thống.
 */
@Entity
@Table(name = "commission_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommissionSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double commissionRate;

    private Boolean isActive;
}

