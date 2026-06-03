package shop.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
public class OrderDto {
    UUID id;
    private CustomerDto customer;
    private Set<ProductDto> products;
    private Double cost;
    private String status;
}
