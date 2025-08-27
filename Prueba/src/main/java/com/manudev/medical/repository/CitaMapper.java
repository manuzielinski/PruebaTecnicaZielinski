package com.manudev.medical.repository;

import com.manudev.medical.model.Cita;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface CitaMapper {
    void insert(Cita c);
    Cita findById(Long id);
    Long findIdByCodigo(@Param("codigo") String codigo);

    List<Map<String,Object>> historialPorPacienteDni(@Param("dni") String dni);
    List<Map<String,Object>> historialPorMedicoDni(@Param("dni") String dni);

    List<Map<String,Object>> historialPorPacienteNombre(@Param("nombre") String nombre);
    List<Map<String,Object>> historialPorMedicoNombre(@Param("nombre") String nombre);

}
