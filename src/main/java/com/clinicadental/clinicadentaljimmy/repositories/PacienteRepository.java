package com.clinicadental.clinicadentaljimmy.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinicadental.clinicadentaljimmy.entities.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
