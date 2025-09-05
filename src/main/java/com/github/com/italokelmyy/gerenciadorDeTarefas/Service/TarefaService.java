package com.github.com.italokelmyy.gerenciadorDeTarefas.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.StatusTarefa;
import org.springframework.stereotype.Service;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.TarefaRepository;

@Service
public class TarefaService {


    private final TarefaRepository repository;

    @Autowired
    public TarefaService(TarefaRepository repository) {
        this.repository = repository;

    }


    public ResponseEntity<?> adicionarTarefa(Tarefa tarefa) {
        tarefa.setStatus(StatusTarefa.PENDENTE);
        repository.save(tarefa);
        return ResponseEntity.ok("Tarefa adicionado com sucesso");
    }

    public ResponseEntity<?> tarefaList() {
        List<Tarefa> tarefas = repository.findAll();

        if (tarefas.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não tem nenhuma tarefa publicada");
        }

        return ResponseEntity.ok(tarefas);
    }

    public ResponseEntity<?> pesquisarPorTarefa(String nome) {

        Optional<Tarefa> tarefa = repository.findByTarefa(nome);

        if (tarefa.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bug não encontrado. Comemore e solte fogos");
        }

        return ResponseEntity.ok(tarefa.get());
    }



    public ResponseEntity<?> excluirTarefa(Long id) {
        Optional<Tarefa> tarefa = repository.findById(id);

        if (tarefa.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarefa não encontrada");
        }
        repository.deleteById(id);
        return ResponseEntity.ok("Tarefa deletado com sucesso");
    }


}