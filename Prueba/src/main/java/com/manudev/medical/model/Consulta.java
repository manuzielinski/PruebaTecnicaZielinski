package com.manudev.medical.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Consulta {
    private Long id;
    private Long citaId;
    private String diagnostico;
    private String tratamiento;
    private LocalDateTime creadoEn;
}
