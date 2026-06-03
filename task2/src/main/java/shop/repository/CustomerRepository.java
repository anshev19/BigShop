package shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import shop.entity.CustomerEntity;
import shop.entity.ProductEntity;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<CustomerEntity, UUID> {
}
