package backend.example.backend.repository;

import backend.example.backend.ENUMS.OrderStatus;
import backend.example.backend.entity.Order;
import backend.example.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByBuyer(User buyer);

    List<Order> findByStatus(OrderStatus status);
}
