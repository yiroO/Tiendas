package com.cloe.courier.model.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddressDTO extends BaseDTO {
    private Long id;

    @NotEmpty(message = "La calle es un valor que no puede estar vacío.")
    private String street;

    @NotEmpty(message = "El número exterior no puede estar vacío.")
    @Pattern(regexp = ".{1,20}", message = "El número exterior debe tener entre 1 y 20 caracteres.")
    private String exteriorNumber;

    @Pattern(regexp = "^\\s*$|.{1,20}", message = "El número interior debe tener entre 1 y 20 caracteres.")
    private String interiorNumber;

    @NotEmpty(message = "La colonia es un valor que no puede estar vacío.")
    private String colony;

    @NotEmpty(message = "El municipio o delegación no puede estar vacío.")
    @Pattern(regexp = ".{1,50}", message = "El municipio o delegación debe tener entre 1 y 50 caracteres.")
    private String municipalityOrDelegation;

    @NotEmpty(message = "La ciudad es un valor que no puede estar vacío.")
    @Pattern(regexp = ".{1,50}", message = "La ciudad debe tener entre 1 y 50 caracteres.")
    private String city;

    @NotEmpty(message = "El estado es un valor que no puede estar vacío.")
    @Pattern(regexp = ".{1,50}", message = "El estado debe tener entre 1 y 50 caracteres.")
    private String state;

    @NotEmpty(message = "El país es un valor que no puede estar vacío.")
    @Pattern(regexp = ".{1,10}", message = "El país debe tener entre 1 y 10 caracteres.")
    private String country;

    @NotEmpty(message = "El código postal es un valor que no puede estar vacío.")
    @Pattern(regexp = ".{1,5}", message = "El código postal debe tener entre exactamente 5 caracteres.")
    private String zipCode;
    private String reference;
}
