package pt.ulusofona.cd.brand.exception;

import java.util.UUID;

public class SupplierNotFoundException extends RuntimeException {
    public SupplierNotFoundException(UUID id) {
        super("Fornecedor não encontrado com id: " + id);
    }
}