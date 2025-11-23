package com.clinicadental.clinicadentaljimmy.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clinicadental.clinicadentaljimmy.dtos.CitaDTO;
import com.clinicadental.clinicadentaljimmy.entities.Cita;
import com.clinicadental.clinicadentaljimmy.services.CitaService;

@RestController
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @GetMapping
    public List<Cita> obtenerCitas() {
        return citaService.obtenerTodas();
    }

    @PostMapping
    public String crearCita(@RequestBody CitaDTO citaDTO) {
        Cita cita = new Cita();
        cita.setFechaHora(citaDTO.getFechaHora());
        return citaService.agendarCita(cita, citaDTO.getPacienteId(), citaDTO.getDentistaId());
    }
}
