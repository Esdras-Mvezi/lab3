package pt.ulusofona.cd.brand.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue
    private UUID id;

    @NotBlank(message = "Nome não pode estar vazio")
    @Size(min = 3, max = 120, message = "Nome deve ter entre 3 e 120 caracteres")
    @Column(nullable = false, length = 120)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "SKU não pode estar vazio")
    @Column(nullable = false, unique = true, length = 255)
    private String sku;

    @NotNull(message = "Preço não pode ser nulo")
    @DecimalMin(value = "0.0", message = "Preço deve ser maior ou igual a 0")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    @Min(value = 0, message = "Estoque não pode ser negativo")
    @Column(nullable = false)
    private int stock;

    @Column(nullable = false, length = 3)
    private String currency = "EUR";

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    // Executado ANTES de salvar no banco (INSERT)
    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    // Executado ANTES de atualizar no banco (UPDATE)
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}