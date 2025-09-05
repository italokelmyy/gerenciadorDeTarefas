package com.github.com.italokelmyy.gerenciadorDeTarefas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import java.util.Optional;


@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    Optional<Tarefa> findByTarefa(String tarefa);
}
