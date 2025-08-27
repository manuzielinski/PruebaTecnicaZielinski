package com.manudev.medical.controller;

import com.manudev.medical.dto.CrearPacienteDTO;
import com.manudev.medical.model.Paciente;
import com.manudev.medical.repository.PacienteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacienteController {

    private final PacienteMapper pacienteMapper;

    @PostMapping
    public Map<String,Object> crear(@Valid @RequestBody CrearPacienteDTO dto) {
        Paciente p = new Paciente();
        p.setNombre(dto.getNombre());
        p.setEdad(dto.getEdad());
        p.setAntecedentes(dto.getAntecedentes());
        p.setDni(dto.getDni());
        pacienteMapper.insert(p);
        return Collections.<String,Object>singletonMap("id", p.getId());
    }

    @GetMapping
    public List<Paciente> listar() {
        return pacienteMapper.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> get(@PathVariable Long id) {
        Paciente p = pacienteMapper.findById(id);
        return (p != null) ? ResponseEntity.ok(p) : ResponseEntity.notFound().build();
    }
}
