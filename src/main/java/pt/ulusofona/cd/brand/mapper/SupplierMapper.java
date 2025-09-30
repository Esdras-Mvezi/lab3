package pt.ulusofona.cd.brand.mapper;

import pt.ulusofona.cd.brand.model.Supplier;
import pt.ulusofona.cd.brand.model.dto.SupplierRequest;
import pt.ulusofona.cd.brand.model.dto.SupplierResponse;

public class SupplierMapper {

    // Converte SupplierRequest → Supplier
    public static Supplier toEntity(SupplierRequest dto) {
        Supplier s = new Supplier();
        s.setCompanyName(dto.getCompanyName().trim());
        s.setEmail(dto.getEmail().trim().toLowerCase());
        s.setPhone(dto.getPhone().trim());
        s.setAddress(dto.getAddress().trim());
        s.setCountry(dto.getCountry().trim());
        s.setTaxId(dto.getTaxId().trim().toUpperCase());
        s.setWebsite(dto.getWebsite() != null ? dto.getWebsite().trim() : null);
        s.setContactPerson(dto.getContactPerson() != null ? dto.getContactPerson().trim() : null);
        s.setActive(dto.getActive() != null ? dto.getActive() : true);
        return s;
    }

    // Converte Supplier → SupplierResponse
    public static SupplierResponse toResponse(Supplier entity) {
        SupplierResponse r = new SupplierResponse();
        r.setId(entity.getId());
        r.setCompanyName(entity.getCompanyName());
        r.setEmail(entity.getEmail());
        r.setPhone(entity.getPhone());
        r.setAddress(entity.getAddress());
        r.setCountry(entity.getCountry());
        r.setTaxId(entity.getTaxId());
        r.setWebsite(entity.getWebsite());
        r.setContactPerson(entity.getContactPerson());
        r.setActive(entity.isActive());
        return r;
    }
}
