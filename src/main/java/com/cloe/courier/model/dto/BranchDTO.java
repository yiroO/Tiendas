package com.cloe.courier.model.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BranchDTO extends BaseDTO {
    private Long id;

    @NotEmpty(message = "El centro de costo es un valor que no puede estar vacío.")
    @Pattern(regexp = ".{1,50}", message = "El centro de costos debe tener entre 1 y 50 caracteres.")
    private String costCenter;

    @NotEmpty(message = "El Gerente es un valor que no puede estar vacío.")
    @Pattern(regexp = ".{1,50}", message = "El gerente es un valor que debe tener entre 1 y 20 caracteres.")
    private String manager;

    @NotEmpty(message = "Atenido por, es un valor que no puede estar vacío.")
    private String attention;
    private String recipient;

    @Pattern(regexp = "^\\s*$|.{1,25}", message = "El teléfono debe tener entre 1 y 20 caracteres.")
    private String phoneNumber;

    @Pattern(regexp = "[-.+_\\w\\s]*@[-.+_\\w]*\\.[-+_\\w]*", message = "El correo electrónico no contiene un formato valido.")
    private String email;

    @NotNull(message = "La dirección de la sucursal no puede estar vacía.")
    private AddressDTO address;
}
