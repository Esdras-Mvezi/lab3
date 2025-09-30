package pt.ulusofona.cd.brand.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pt.ulusofona.cd.brand.exception.ProductNotFoundException;
import pt.ulusofona.cd.brand.mapper.ProductMapper;
import pt.ulusofona.cd.brand.model.Product;
import pt.ulusofona.cd.brand.model.dto.ProductRequest;
import pt.ulusofona.cd.brand.repository.ProductRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repo;

    public Product createProduct(ProductRequest request) {

        if (repo.existsBySkuIgnoreCase(request.getSku())) {
            throw new IllegalArgumentException("SKU já existe. Deve ser único.");
        }

        Product product = ProductMapper.toEntity(request);


        return repo.save(product);
    }

    public Product getProductById(UUID id) {
        return repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product updateProduct(UUID id, ProductRequest request) {
        Product existing = getProductById(id);

        existing.setName(request.getName().trim());
        existing.setDescription(request.getDescription());


        if (!existing.getSku().equalsIgnoreCase(request.getSku())
                && repo.existsBySkuIgnoreCase(request.getSku())) {
            throw new IllegalArgumentException("SKU já existe. Deve ser único.");
        }

        existing.setSku(request.getSku().trim().toUpperCase());
        existing.setPrice(request.getPrice());
        existing.setStock(request.getStock());
        existing.setCurrency(request.getCurrency() != null ? request.getCurrency() : "EUR");

        // JPA atualiza timestamp automaticamente (@PreUpdate)
        return repo.save(existing);
    }

    public void deleteProduct(UUID id) {
        if (!repo.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        repo.deleteById(id);
    }
}
