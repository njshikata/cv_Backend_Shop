package backend.example.backend.repository;

import backend.example.backend.ENUMS.DisputeStatus;
import backend.example.backend.entity.Dispute;
import backend.example.backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DisputeRepository extends JpaRepository<Dispute, Long> {

    List<Dispute> findByOrder(Order order);

    List<Dispute> findByStatus(DisputeStatus status);
}

