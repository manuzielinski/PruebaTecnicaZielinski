package com.manudev.medical.dto;
import lombok.Data;
import javax.validation.constraints.*;

@Data
public class CrearPacienteDTO {
    @NotBlank private String nombre;
    @NotNull @Min(0) private Integer edad;
    private String antecedentes;
    @NotBlank @Pattern(regexp="^[0-9]{7,10}$") private String dni;
}
