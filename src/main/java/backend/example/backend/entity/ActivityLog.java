package backend.example.backend.entity;

import backend.example.backend.ENUMS.ActivityAction;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * ActivityLog entity
 * Lưu toàn bộ lịch sử hoạt động quan trọng trong hệ thống.
 * Dùng cho audit, tracking và quản lý bởi Admin.
 */
@Entity
@Table(name = "activity_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * User thực hiện hành động
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    /**
     * Hành động thực hiện (CREATE_PRODUCT, APPROVE_SHOP, etc.)
     */
    @Enumerated(EnumType.STRING)
    private ActivityAction action;

    /**
     * Loại đối tượng bị tác động (SHOP, PRODUCT, ORDER, WITHDRAW, DISPUTE...)
     */
    private String targetType;

    /**
     * ID của đối tượng bị tác động
     */
    private Long targetId;

    /**
     * Mô tả chi tiết hành động
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime createdAt;
}

