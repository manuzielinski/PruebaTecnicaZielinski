package com.manudev.medical.model;
import lombok.Data;

@Data
public class Medico {
    private Long id;
    private String nombre;
    private String especialidad;
    private String dni;
}
