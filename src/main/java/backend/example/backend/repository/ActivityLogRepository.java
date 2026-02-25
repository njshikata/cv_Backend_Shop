package backend.example.backend.repository;

import backend.example.backend.ENUMS.ActivityAction;
import backend.example.backend.entity.ActivityLog;
import backend.example.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {

    List<ActivityLog> findByUser(User user);

    List<ActivityLog> findByAction(ActivityAction action);

    List<ActivityLog> findByTargetType(String targetType);
}

