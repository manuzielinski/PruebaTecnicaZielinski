package com.manudev.medical.service;

import com.manudev.medical.dto.AgendarCitaDTO;
import com.manudev.medical.exception.BusinessException;
import com.manudev.medical.exception.NotFoundException;
import com.manudev.medical.model.Cita;
import com.manudev.medical.repository.CitaMapper;
import com.manudev.medical.repository.MedicoMapper;
import com.manudev.medical.repository.PacienteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CitaService {
    private final CitaMapper citaMapper;
    private final MedicoMapper medicoMapper;
    private final PacienteMapper pacienteMapper;

    @Transactional
    public Long agendar(AgendarCitaDTO dto) {
        if (dto.getFecha().isBefore(LocalDate.now())) {
            throw new BusinessException("No se permiten fechas pasadas");
        }

        Long medId = dto.getMedicoId();
        if (medId == null) {
            medId = medicoMapper.findIdByDni(dto.getMedicoDni());
            if (medId == null) throw new NotFoundException("Médico inexistente (DNI)");
        }

        Long pacId = dto.getPacienteId();
        if (pacId == null) {
            pacId = pacienteMapper.findIdByDni(dto.getPacienteDni());
            if (pacId == null) throw new NotFoundException("Paciente inexistente (DNI)");
        }

        Cita c = new Cita();
        c.setFecha(dto.getFecha());
        c.setHora(dto.getHora());
        c.setMedicoId(medId);
        c.setPacienteId(pacId);
        c.setCodigo(generarCodigoCorto());

        try {
            citaMapper.insert(c);
        } catch (DuplicateKeyException ex) {
            throw new BusinessException("El médico ya tiene una cita en ese horario");
        }

        return c.getId();
    }

    private String generarCodigoCorto() {
        return UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12)
                .toUpperCase();
    }
}
