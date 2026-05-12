package com.guilherme.controleDeEquipamentos.controllers;

import com.guilherme.controleDeEquipamentos.models.Equipamento;
import com.guilherme.controleDeEquipamentos.repositories.EquipamentoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipamentos")
public class EquipamentoController {

    @Autowired
    private EquipamentoRepository repository;

    @GetMapping
    public List<Equipamento> listarTodos() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<Equipamento> criar(@RequestBody @Valid Equipamento equipamento) {
        Equipamento salvo = repository.save(equipamento);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }
}
