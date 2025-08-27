package com.manudev.medical.dto;

import lombok.Data;
import javax.validation.constraints.*;

@Data
public class RegistrarConsultaDTO {
    private Long citaId;

    @Pattern(regexp = "^[A-Z0-9]{8,16}$", message = "código inválido")
    private String citaCodigo;

    @NotBlank private String diagnostico;
    @NotBlank private String tratamiento;

    @AssertTrue(message = "Debe enviar citaCodigo o citaId")
    public boolean modoValido() {
        return (citaId != null) || (citaCodigo != null && !citaCodigo.trim().isEmpty());
    }

    public void setCitaCodigo(String citaCodigo) {
        this.citaCodigo = (citaCodigo == null) ? null : citaCodigo.trim().toUpperCase();
    }
}
