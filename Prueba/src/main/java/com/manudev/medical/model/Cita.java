package com.manudev.medical.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class Cita {
    private Long id;
    private LocalDate fecha;
    private String hora;
    private Long medicoId;
    private Long pacienteId;
    private String codigo;
}
