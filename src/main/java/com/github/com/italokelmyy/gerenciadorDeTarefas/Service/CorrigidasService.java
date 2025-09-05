package com.github.com.italokelmyy.gerenciadorDeTarefas.Service;


import java.util.List;
import java.util.Optional;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Configuration.RabbitMQConfig;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.StatusTarefa;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.TarefasCorrigidas;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.CorrigidasRepository;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.TarefaRepository;

@Service
public class CorrigidasService {


    private final TarefaRepository repository;
    private final CorrigidasRepository corrigidasRepository;
    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public CorrigidasService(TarefaRepository repository, CorrigidasRepository corrigidasRepository, RabbitTemplate rabbitTemplate) {
        this.repository = repository;
        this.corrigidasRepository = corrigidasRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    public ResponseEntity<?> adicionarBugCorrigido(Tarefa tarefa, StatusTarefa status) {
        Optional<Tarefa> findById = repository.findById(tarefa.getId());

        if (findById.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarefa não encontrada");
        }

        Tarefa correcao = findById.get();

        TarefasCorrigidas tarefasCorrigidas = new TarefasCorrigidas(
                correcao.getId(),
                correcao.getTarefa(),
                correcao.getDescricao());


        tarefasCorrigidas.setStatus(StatusTarefa.CONCLUIDA);

        if (status == StatusTarefa.CONCLUIDA) {
            System.out.println("Publicando objeto Tarefa como JSON para a fila: " + tarefasCorrigidas.getId());
            rabbitTemplate.convertAndSend(RabbitMQConfig.FILA_TAREFA_CONCLUIDA, tarefa);
        }

        corrigidasRepository.save(tarefasCorrigidas);
        return ResponseEntity.ok("Tarefa corrigida adicionado com sucesso");
    }

    public ResponseEntity<?> mostrarTarefasCorrigidas() {

        List<TarefasCorrigidas> tarefasCorrigidas = corrigidasRepository.findAll();

        if (tarefasCorrigidas.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nenhum bug foi corrigido");
        }


        return ResponseEntity.ok(tarefasCorrigidas);
    }

    public ResponseEntity<?> excluirTarefa(TarefasCorrigidas id) {

        Optional<TarefasCorrigidas> tOptional = corrigidasRepository.findById(id.getId());

        if (tOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarefa não encontrada");
        }
        corrigidasRepository.deleteById(id.getId());
        return ResponseEntity.ok("Tarefa excluida com sucesso");
    }


}
