package com.manudev.medical.repository;

import com.manudev.medical.model.Consulta;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;

@Mapper
public interface ConsultaMapper {
    void insert(Consulta c);
    Consulta findByCitaId(Long citaId);

    Long findIdByMedicoDniFechaHora(@Param("medicoDni") String medicoDni,
                                    @Param("fecha") LocalDate fecha,
                                    @Param("hora") String hora);

    Long findIdByClaves(@Param("medicoDni") String medicoDni,
                        @Param("pacienteDni") String pacienteDni,
                        @Param("fecha") LocalDate fecha,
                        @Param("hora") String hora);
}
