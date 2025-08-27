package com.manudev.medical.controller;

import com.manudev.medical.dto.CrearMedicoDTO;
import com.manudev.medical.model.Medico;
import com.manudev.medical.repository.MedicoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/medicos")
@RequiredArgsConstructor
public class MedicoController {

    private final MedicoMapper medicoMapper;

    @PostMapping
    public Map<String,Object> crear(@Valid @RequestBody CrearMedicoDTO dto) {
        Medico m = new Medico();
        m.setNombre(dto.getNombre());
        m.setEspecialidad(dto.getEspecialidad());
        m.setDni(dto.getDni());
        medicoMapper.insert(m);
        return Collections.<String,Object>singletonMap("id", m.getId());
    }

    @GetMapping
    public List<Medico> listar() {
        return medicoMapper.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medico> get(@PathVariable Long id) {
        Medico m = medicoMapper.findById(id);
        return (m != null) ? ResponseEntity.ok(m) : ResponseEntity.notFound().build();
    }
}
