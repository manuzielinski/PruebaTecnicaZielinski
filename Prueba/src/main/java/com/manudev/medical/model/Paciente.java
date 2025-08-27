package com.manudev.medical.model;
import lombok.Data;

@Data
public class Paciente {
    private Long id;
    private String nombre;
    private Integer edad;
    private String antecedentes;
    private String dni;
}
