package backend.example.backend.repository;

import backend.example.backend.entity.CommissionSetting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CommissionSettingRepository extends JpaRepository<CommissionSetting, Long> {

    Optional<CommissionSetting> findByIsActiveTrue();
}

