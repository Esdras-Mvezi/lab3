package pt.ulusofona.cd.brand.model.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequest {
    @NotBlank(message = "Nome não pode estar vazio")
    @Size(min = 3, max = 120, message = "Nome deve ter entre 3 e 120 caracteres")
    private String name;

    private String description;

    @NotBlank(message = "SKU não pode estar vazio")
    private String sku;

    @NotNull(message = "Preço não pode ser nulo")
    @DecimalMin(value = "0.0", message = "Preço deve ser maior ou igual a 0")
    private BigDecimal price;

    @Min(value = 0, message = "Estoque não pode ser negativo")
    private int stock;

    private String currency = "EUR";
}