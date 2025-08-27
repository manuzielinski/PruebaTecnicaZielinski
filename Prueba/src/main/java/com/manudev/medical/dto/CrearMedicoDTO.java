package com.manudev.medical.dto;
import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Data
public class CrearMedicoDTO {
    @NotBlank private String nombre;
    @NotBlank private String especialidad;
    @NotBlank @Pattern(regexp="^[0-9]{7,10}$") private String dni;
}
