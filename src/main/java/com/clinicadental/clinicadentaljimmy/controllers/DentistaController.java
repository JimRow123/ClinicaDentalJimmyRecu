package com.clinicadental.clinicadentaljimmy.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clinicadental.clinicadentaljimmy.entities.Dentista;
import com.clinicadental.clinicadentaljimmy.repositories.DentistaRepository;

@RestController
@RequestMapping("/dentistas")
public class DentistaController {

    @Autowired
    private DentistaRepository dentistaRepository;

    @GetMapping
    public List<Dentista> obtenerDentistas() {
        return dentistaRepository.findAll();
    }

    @PostMapping
    public Dentista crearDentista(@RequestBody Dentista dentista) {
        return dentistaRepository.save(dentista);
    }
}
