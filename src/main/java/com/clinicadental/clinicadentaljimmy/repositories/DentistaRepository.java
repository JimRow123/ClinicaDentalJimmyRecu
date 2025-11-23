package com.clinicadental.clinicadentaljimmy.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinicadental.clinicadentaljimmy.entities.Dentista;

@Repository
public interface DentistaRepository extends JpaRepository<Dentista, Long> {}
