package pt.ulusofona.cd.brand.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class SupplierResponse {
    private UUID id;
    private String companyName;
    private String email;
    private String phone;
    private String address;
    private String country;
    private String taxId;
    private String website;
    private String contactPerson;
    private boolean active;
}
