package com.guilherme.controleDeEquipamentos.controllers;

import com.guilherme.controleDeEquipamentos.models.Equipamento;
import com.guilherme.controleDeEquipamentos.repositories.EquipamentoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
    public ResponseEntity<Object> buscarPorId(@PathVariable Long id) {
        Optional<Equipamento> equipamento = repository.findById(id);
        if (equipamento.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Erro: Equipamento com ID " + id + " não encontrado.");
        }
        return ResponseEntity.ok(equipamento.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> atualizar(@PathVariable Long id, @RequestBody @Valid Equipamento equipamentoAtualizado) {
        Optional<Equipamento> equipamentoOptional = repository.findById(id);

        if (equipamentoOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Erro: Não foi possível atualizar. Equipamento com ID " + id + " não existe.");
        }

        Equipamento equipamento = equipamentoOptional.get();
        equipamento.setNome(equipamentoAtualizado.getNome());
        equipamento.setDescricao(equipamentoAtualizado.getDescricao());
        equipamento.setResponsavel(equipamentoAtualizado.getResponsavel());
        equipamento.setEmprestado(equipamentoAtualizado.isEmprestado());

        return ResponseEntity.ok(repository.save(equipamento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Erro: Não foi possível deletar. Equipamento com ID " + id + " não encontrado.");
        }
        repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Equipamento deletado com sucesso!");
    }

    @PatchMapping("/{id}/emprestar")
    public ResponseEntity<Object> emprestarEquipamento(@PathVariable Long id) {
        Optional<Equipamento> equipamentoOptional = repository.findById(id);

        if (equipamentoOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Erro: Equipamento não encontrado.");
        }

        Equipamento equipamento = equipamentoOptional.get();


        if (equipamento.isEmprestado()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Conflito: O equipamento '" + equipamento.getNome() + "' já está emprestado para " + equipamento.getResponsavel() + ".");
        }


        equipamento.setEmprestado(true);
        repository.save(equipamento);

        return ResponseEntity.ok("Sucesso: Equipamento emprestado com sucesso!");
    }
}