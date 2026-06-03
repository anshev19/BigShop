package shop.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import shop.dto.OrderDto;
import shop.dto.ProductDto;
import shop.entity.OrderEntity;
import shop.entity.ProductEntity;
import shop.service.OrderService;
import shop.service.ProductService;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@Validated
public class BigShopController {
    private final ProductService productService;
    private final OrderService orderService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping("/api/products")
    public ResponseEntity<String> getAllProducts() throws JsonProcessingException {
        List<ProductEntity> products = productService.getAllProducts();
        String json = objectMapper
                .writeValueAsString(products);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }

    @GetMapping("/api/product/{id}")
    public ResponseEntity<String> getProductDetails(@PathVariable UUID id) throws JsonProcessingException {
        ProductEntity product = productService.getProductDetails(id);
        String json = objectMapper
                .writeValueAsString(product);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }

    @PostMapping("/api/product/create")
    public ResponseEntity<UUID> createProduct(@RequestBody @NotBlank String productDto) throws JsonProcessingException {
        ProductDto dto = objectMapper.readValue(productDto, ProductDto.class);
        UUID id = productService.createProduct(dto);
        return ResponseEntity.ok(id);
    }

    @PutMapping("/api/product/update/{id}")
    public ResponseEntity<Void> updateProductInfo(@PathVariable UUID id,
                                                  @RequestBody String productDto) throws JsonProcessingException {
        ProductDto dto = objectMapper.readValue(productDto, ProductDto.class);
        productService.updateProduct(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/api/product/delete/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/api/order/create")
    public void createOrder(@RequestBody String orderDto) throws JsonProcessingException {
        OrderDto dto = objectMapper.readValue(orderDto, OrderDto.class);
        UUID id = orderService.createOrder(dto);
        ResponseEntity.ok(id);
    }

    @GetMapping("/api/order/{id}")
    public ResponseEntity<String> getOrderInfo(@PathVariable UUID id) throws JsonProcessingException {
        OrderEntity order = orderService.getOrderDetails(id);
        String json = objectMapper
                .writeValueAsString(order);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }
}
