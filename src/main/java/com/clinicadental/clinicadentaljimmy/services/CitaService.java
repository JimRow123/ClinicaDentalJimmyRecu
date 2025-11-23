package com.clinicadental.clinicadentaljimmy.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clinicadental.clinicadentaljimmy.entities.Cita;
import com.clinicadental.clinicadentaljimmy.entities.Dentista;
import com.clinicadental.clinicadentaljimmy.entities.Paciente;
import com.clinicadental.clinicadentaljimmy.repositories.CitaRepository;
import com.clinicadental.clinicadentaljimmy.repositories.DentistaRepository;
import com.clinicadental.clinicadentaljimmy.repositories.PacienteRepository;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private DentistaRepository dentistaRepository;

    // Agendar cita usando IDs
    public String agendarCita(Cita cita, Long pacienteId, Long dentistaId) {

        // Buscar los objetos completos
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        Dentista dentista = dentistaRepository.findById(dentistaId)
                .orElseThrow(() -> new RuntimeException("Dentista no encontrado"));

        cita.setPaciente(paciente);
        cita.setDentista(dentista);

        // Validar si ya existe cita para ese dentista en esa fecha
        Optional<Cita> citaExistente = citaRepository.findByDentistaAndFechaHora(
                dentista,
                cita.getFechaHora()
        );

        if (citaExistente.isPresent()) {
            return "ERROR: El dentista ya tiene una cita en esa fecha y hora.";
        }

        citaRepository.save(cita);
        return "Cita agendada exitosamente.";
    }

    // Listar todas las citas
    public List<Cita> obtenerTodas() {
        return citaRepository.findAll();
    }
}
