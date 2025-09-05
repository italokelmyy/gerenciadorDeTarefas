package com.github.com.italokelmyy.gerenciadorDeTarefas.Controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.StatusTarefa;
import org.springframework.web.bind.annotation.*;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Service.TarefaService;



@RestController
@RequestMapping("/tarefas")
public class TarefaController {



    private final TarefaService service;
    @Autowired
    public TarefaController(TarefaService service) {
        this.service = service;
    }

    @GetMapping("/list")
    public ResponseEntity<?> list() {
        return service.tarefaList();
    }

    @GetMapping("/pesquisarPorNome/{nome}")
    public ResponseEntity<?> pesquisarPorTarefa(@RequestParam String nome) {
        return service.pesquisarPorTarefa(nome);
    }

    @PostMapping("/adicionar")
    public ResponseEntity<?> adicionarTarefa(@RequestBody @Valid Tarefa tarefa) {
        return service.adicionarTarefa(tarefa);
    }



    @DeleteMapping("/deletById")
    public ResponseEntity<?> deletarTarefa(@RequestBody Tarefa tarefa) {
        return service.excluirTarefa(tarefa.getId());
    }

}
