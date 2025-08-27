package com.manudev.medical.repository;

import com.manudev.medical.model.Paciente;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PacienteMapper {
    void insert(Paciente p);
    Paciente findById(Long id);
    List<Paciente> findAll();
    Long findIdByDni(String dni);
}
