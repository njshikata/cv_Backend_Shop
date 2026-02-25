package backend.example.backend.repository;

import backend.example.backend.ENUMS.PaymentStatus;
import backend.example.backend.entity.Order;
import backend.example.backend.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByOrder(Order order);

    List<Payment> findByStatus(PaymentStatus status);
}

