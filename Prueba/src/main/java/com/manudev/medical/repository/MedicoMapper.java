package com.manudev.medical.repository;

import com.manudev.medical.model.Medico;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MedicoMapper {
    void insert(Medico m);
    Medico findById(Long id);
    List<Medico> findAll();
    Long findIdByDni(String dni);
}

