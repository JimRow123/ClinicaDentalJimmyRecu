package com.clinicadental.clinicadentaljimmy.repositories;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinicadental.clinicadentaljimmy.entities.Cita;
import com.clinicadental.clinicadentaljimmy.entities.Dentista;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    Optional<Cita> findByDentistaAndFechaHora(Dentista dentista, LocalDateTime fechaHora);

}
