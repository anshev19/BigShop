package shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import shop.entity.OrderEntity;
import shop.entity.ProductEntity;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<OrderEntity, UUID> {
}
