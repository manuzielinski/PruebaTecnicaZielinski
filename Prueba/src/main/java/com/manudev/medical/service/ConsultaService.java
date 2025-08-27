package com.manudev.medical.service;

import com.manudev.medical.dto.RegistrarConsultaDTO;
import com.manudev.medical.exception.BusinessException;
import com.manudev.medical.exception.NotFoundException;
import com.manudev.medical.model.Consulta;
import com.manudev.medical.repository.CitaMapper;
import com.manudev.medical.repository.ConsultaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ConsultaService {
    private final CitaMapper citaMapper;
    private final ConsultaMapper consultaMapper;

    @Transactional
    public Long registrar(RegistrarConsultaDTO dto) {
        Long citaId = dto.getCitaId();
        if (citaId == null) {
            String codigo = dto.getCitaCodigo();
            if (codigo != null) codigo = codigo.trim().toUpperCase();
            if (codigo == null || codigo.isEmpty()) {
                throw new BusinessException("Debe informar el código de cita o el ID");
            }

            Long id = citaMapper.findIdByCodigo(codigo);
            if (id == null) throw new NotFoundException("Cita inexistente (código)");
            citaId = id;
        }

        if (citaMapper.findById(citaId) == null) throw new NotFoundException("Cita inexistente");
        if (consultaMapper.findByCitaId(citaId) != null) throw new BusinessException("La cita ya tiene consulta");

        Consulta con = new Consulta();
        con.setCitaId(citaId);
        con.setDiagnostico(dto.getDiagnostico());
        con.setTratamiento(dto.getTratamiento());

        try {
            consultaMapper.insert(con);
        } catch (DuplicateKeyException e) {
            throw new BusinessException("La cita ya tiene consulta");
        }
        return con.getId();
    }
}
