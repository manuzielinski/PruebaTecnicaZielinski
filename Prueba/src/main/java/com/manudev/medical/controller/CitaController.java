package com.manudev.medical.controller;

import com.manudev.medical.dto.AgendarCitaDTO;
import com.manudev.medical.model.Cita;
import com.manudev.medical.repository.CitaMapper;
import com.manudev.medical.service.CitaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {
    private final CitaService citaService;
    private final CitaMapper citaMapper;

    @PostMapping
    public ResponseEntity<Map<String,Object>> agendar(@Valid @RequestBody AgendarCitaDTO dto) {
        Long id = citaService.agendar(dto);
        String codigo = citaMapper.findById(id).getCodigo();

        Map<String,Object> body = new HashMap<>();
        body.put("id", id);
        body.put("codigo", codigo);

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping("/{id}")
    public Cita get(@PathVariable Long id) {
        return citaMapper.findById(id);
    }


}
