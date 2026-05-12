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

    @GetMapping("/{id}")
    public ResponseEntity<Equipamento> buscarPorId(@PathVariable Long id) {
        return repository.findById(id).map(equipamento -> ResponseEntity.ok(equipamento)).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Equipamento> atualizar(@PathVariable Long id, @RequestBody @Valid Equipamento equipamentoAtualizado) {
        return repository.findById(id)
                .map(equipamento -> {
                    equipamento.setNome(equipamentoAtualizado.getNome());
                    equipamento.setDescricao(equipamentoAtualizado.getDescricao());
                    equipamento.setResponsavel(equipamentoAtualizado.getResponsavel());
                    equipamento.setEmprestado(equipamentoAtualizado.isEmprestado());
                    Equipamento salvo = repository.save(equipamento);
                    return ResponseEntity.ok(salvo);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}


