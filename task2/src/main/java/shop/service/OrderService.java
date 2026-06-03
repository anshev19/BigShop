package shop.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import shop.dto.CustomerDto;
import shop.dto.OrderDto;
import shop.dto.ProductDto;
import shop.entity.CustomerEntity;
import shop.entity.OrderEntity;
import shop.entity.ProductEntity;
import shop.repository.OrderRepository;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderService {
    private final CustomerService customerService;
    private final OrderRepository orderRepository;
    public UUID createOrder(OrderDto dto) {
        CustomerEntity customer = customerService.getCustomer(dto.getCustomer().getId());
        Set<ProductDto> productDtoSet = dto.getProducts();
        Set<ProductEntity> productEntitySet = productDtoSet.stream()
                .map(productDto -> ProductEntity.builder()
                        .id(productDto.getId())
                        .productName(productDto.getProductName())
                        .productDescription(productDto.getProductDescription())
                        .quantityInStock(productDto.getQuantityInStock())
                        .cost(productDto.getCost())
                        .build())
                .collect(Collectors.toSet());
        OrderEntity orderEntity = OrderEntity.builder()
                .customer(customer)
                .products(productEntitySet)
                .cost(dto.getCost())
                .status(dto.getStatus())
                .build();
        OrderEntity createdOrder = orderRepository.save(orderEntity);
        return createdOrder.getId();
    }

    public OrderEntity getOrderDetails(UUID id) {
        return orderRepository.findById(id).orElseThrow();
    }
}
