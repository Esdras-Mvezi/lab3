package pt.ulusofona.cd.brand.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import pt.ulusofona.cd.brand.repository.Identifiable;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class Supplier implements Identifiable {
    private UUID id;

    @NotBlank(message = "Nome da empresa não pode estar vazio")
    @Size(min = 3, max = 150, message = "Nome da empresa deve ter entre 3 e 150 caracteres")
    private String companyName;

    @NotBlank(message = "Email não pode estar vazio")
    @Email(message = "Email deve ser válido")
    private String email;

    @NotBlank(message = "Telefone não pode estar vazio")
    @Pattern(regexp = "^\\+?[0-9]{9,15}$", message = "Telefone deve ter entre 9 e 15 dígitos")
    private String phone;

    @NotBlank(message = "Endereço não pode estar vazio")
    private String address;

    @NotBlank(message = "País não pode estar vazio")
    private String country;

    @NotBlank(message = "Tax ID não pode estar vazio")
    private String taxId;

    private String website;

    private String contactPerson;

    private boolean active = true;

    private Instant createdAt;
    private Instant updatedAt;
}
