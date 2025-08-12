package com.cloe.courier.model.dto;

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
public class RoleDTO extends BaseDTO {
    private Long id;

    @NotEmpty(message = "El nombre es un valor que no puede estar vació.")
    @Pattern(regexp = ".{1,50}")
    private String name;
    private String description;

    @NotEmpty(message = "Los accesos, es una lista que no puede estar vacía.")
    private List<RoleAccessDTO> accesses;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RoleAccessDTO extends BaseDTO {
        private Long id;

        @NotEmpty(message = "El módulo del acceso es un valor que no puede estar vació.")
        @Pattern(regexp = ".{1,50}")
        private String module;

        @NotEmpty(message = "Los permisos dentro del acceso, es una lista que no puede estar vacía.")
        private List<String> permissions;
    }
}
