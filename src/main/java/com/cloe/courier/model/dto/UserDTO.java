package com.cloe.courier.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO extends BaseDTO {
    private Long id;

    @NotEmpty(message = "El correo electrónico es un valor que no puede estar vacío.")
    @Email(message = "El formato del correo electrónico es inválido.")
    private String email;

    @NotEmpty(message = "El nombre de usuario es un valor que no puede estar vacío.")
    @Pattern(regexp = ".{1,50}", message = "El nombre de usuario debe tener entre 1 y 50 caracteres.")
    private String username;
    private String password;

//    @NotNull(message = "El usuario debe tener al menos un rol.")
    private List<RoleDTO> roles;
    private List<BranchDTO> branches;
    private CollaboratorDTO collaborator;
    private boolean superUser;
}
