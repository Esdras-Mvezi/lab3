package pt.ulusofona.cd.brand.mapper;

import pt.ulusofona.cd.brand.model.Product;
import pt.ulusofona.cd.brand.model.dto.ProductRequest;
import pt.ulusofona.cd.brand.model.dto.ProductResponse;

public class ProductMapper {

    // Converte ProductRequest → Product
    public static Product toEntity(ProductRequest dto) {
        Product p = new Product();
        p.setName(dto.getName().trim()); // Remove espaços extras
        p.setDescription(dto.getDescription());
        p.setSku(dto.getSku().trim().toUpperCase()); // Normaliza SKU
        p.setPrice(dto.getPrice());
        p.setStock(dto.getStock());
        p.setCurrency(dto.getCurrency() != null ? dto.getCurrency() : "EUR");
        return p;
    }

    // Converte Product → ProductResponse
    public static ProductResponse toResponse(Product entity) {
        ProductResponse r = new ProductResponse();
        r.setId(entity.getId());
        r.setName(entity.getName());
        r.setDescription(entity.getDescription());
        r.setSku(entity.getSku());
        r.setPrice(entity.getPrice());
        r.setStock(entity.getStock());
        r.setCurrency(entity.getCurrency());
        return r;
    }
}
