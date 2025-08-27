package com.manudev.medical.controller;

import com.manudev.medical.repository.CitaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/historial")
@RequiredArgsConstructor
public class HistorialController {

    private final CitaMapper citaMapper;


    @GetMapping(value = "/paciente", params = "dni")
    public List<Map<String,Object>> pacientePorDni(@RequestParam String dni) {
        return citaMapper.historialPorPacienteDni(dni);
    }

    @GetMapping(value = "/paciente", params = "nombre")
    public List<Map<String,Object>> pacientePorNombre(@RequestParam String nombre) {
        return citaMapper.historialPorPacienteNombre(nombre);
    }

    @GetMapping(value = "/medico", params = "dni")
    public List<Map<String,Object>> medicoPorDni(@RequestParam String dni) {
        return citaMapper.historialPorMedicoDni(dni);
    }

    @GetMapping(value = "/medico", params = "nombre")
    public List<Map<String,Object>> medicoPorNombre(@RequestParam String nombre) {
        return citaMapper.historialPorMedicoNombre(nombre);
    }
}
