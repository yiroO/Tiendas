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
public class CollaboratorDTO extends BaseDTO {
    private Long id;

    @NotEmpty(message = "El nombre es un valor que no puede estar vacío.")
    @Pattern(regexp = "^.{1,150}", message = "El nombre debe tener entre 1 y 150 caracteres.")
    private String name;

    @NotEmpty(message = "El primer appellido es un valor que no puede estar vacío.")
    @Pattern(regexp = "^.{1,150}", message = "El primer apellido debe tener entre 1 y 150 caracteres.")
    private String firstSurname;

    @Pattern(regexp = "^\\s*$|.{1,150}", message = "El segundo apellido debe tener entre 1 y 150 caracteres.")
    private String secondSurname;

    @Pattern(regexp = "^$|^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$",
            message = "La fecha de nacimiento debe estar en formato dd/MM/yyyy.")
    private String birthdate;

    @Pattern(regexp = "^\\s*$|.{1,25}", message = "El teléfono debe tener entre 1 y 20 caracteres.")
    private String phoneNumber;

    @Pattern(regexp = "[-.+_\\w\\s]*@[-.+_\\w]*\\.[-+_\\w]*", message = "El correo electrónico no contiene un formato valido.")
    private String email;

    private AddressDTO address;
}
