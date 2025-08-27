package com.manudev.medical.dto;
import lombok.Data;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Data
public class AgendarCitaDTO {
    @NotNull
    private LocalDate fecha;

    @NotBlank
    @Pattern(regexp="^([01]\\d|2[0-3]):[0-5]\\d$")
    private String hora;
    private Long medicoId;
    private Long pacienteId;
    @NotBlank @Pattern(regexp="^[0-9]{7,10}$")
    private String medicoDni;
    @NotBlank @Pattern(regexp="^[0-9]{7,10}$")
    private String pacienteDni;
}
