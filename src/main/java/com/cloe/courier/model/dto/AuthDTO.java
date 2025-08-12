package com.cloe.courier.model.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthDTO extends BaseDTO {
    @NotEmpty(message = "El nombre de usuario / correo no puede estar vacío.")
    private String user;

    @NotEmpty(message = "La contraseña no puede estar vacía.")
    private String password;
}
