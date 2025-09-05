package com.github.com.italokelmyy.gerenciadorDeTarefas.Controller;



import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.StatusTarefa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.TarefasCorrigidas;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Service.CorrigidasService;

@RestController
@RequestMapping("/tarefas")
public class CorrigidasController {


    private final CorrigidasService service;
    @Autowired
    public CorrigidasController(CorrigidasService service) {
        this.service = service;
    }

    @GetMapping("/mostrarCorrigidas")
    public ResponseEntity<?> tarefasCorrigidas() {
        return service.mostrarTarefasCorrigidas();
    }

    @PostMapping("/bugCorrigido")
    public ResponseEntity<?> adicionar(@RequestBody  Tarefa tarefa) {
        StatusTarefa status = StatusTarefa.CONCLUIDA;
        return service.adicionarBugCorrigido(tarefa, status);
    }

    @DeleteMapping("/clear")
    public ResponseEntity<?> excluirById(@RequestBody TarefasCorrigidas corrigidas) {
        return service.excluirTarefa(corrigidas);
    }

}
