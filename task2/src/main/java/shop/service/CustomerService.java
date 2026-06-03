package shop.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import shop.entity.CustomerEntity;
import shop.repository.CustomerRepository;

import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerEntity getCustomer(UUID id) {
        return customerRepository.findById(id).orElseThrow();
    }
}
