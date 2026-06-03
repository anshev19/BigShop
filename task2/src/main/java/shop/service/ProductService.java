package shop.service;

import lombok.AllArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import shop.dto.ProductDto;
import shop.entity.ProductEntity;
import shop.repository.ProductRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<ProductEntity> getAllProducts() {
        return productRepository.findAll();
    }

    public ProductEntity getProductDetails(UUID id) {
        return productRepository.findById(id).orElseThrow();
    }

    public UUID createProduct(ProductDto dto) {
        ProductEntity product = ProductEntity.builder()
                .productName(dto.getProductName())
                .productDescription(dto.getProductDescription())
                .quantityInStock(dto.getQuantityInStock())
                .cost(dto.getCost())
                .build();
        ProductEntity createdProduct = productRepository.save(product);
        return createdProduct.getId();
    }

    public void updateProduct(UUID id,
                              ProductDto dto) {
        ProductEntity product = productRepository.findById(id).orElseThrow();
        product.setProductName(dto.getProductName());
        product.setProductDescription(dto.getProductDescription());
        product.setCost(dto.getCost());
        product.setQuantityInStock(dto.getQuantityInStock());
        productRepository.save(product);
    }

    public void deleteProduct(UUID id) {
        ProductEntity product = productRepository.findById(id).orElseThrow();
        productRepository.delete(product);
    }
}
