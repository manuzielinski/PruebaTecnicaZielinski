package com.manudev.medical.controller;

import com.manudev.medical.dto.RegistrarConsultaDTO;
import com.manudev.medical.service.ConsultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/consultas")
@RequiredArgsConstructor
public class ConsultaController {
    private final ConsultaService consultaService;

    @PostMapping
    public Map<String,Object> registrar(@Valid @RequestBody RegistrarConsultaDTO dto) {
        Long id = consultaService.registrar(dto);
        return Collections.<String,Object>singletonMap("id", id);
    }
}
