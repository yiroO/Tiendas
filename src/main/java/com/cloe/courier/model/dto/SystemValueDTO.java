package com.cloe.courier.model.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SystemValueDTO extends BaseDTO {
    private Long id;

    @NotEmpty(message = "El tipo es un campo obligatorio.")
    private String type;

    @NotEmpty(message = "El valor es un campo obligatorio.")
    private String value;

    @NotEmpty(message = "La etiqueta para mostrar es un campo obligatorio.")
    private String showValue;
}
