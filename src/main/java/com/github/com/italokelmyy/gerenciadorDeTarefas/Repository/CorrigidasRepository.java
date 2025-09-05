package com.github.com.italokelmyy.gerenciadorDeTarefas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.TarefasCorrigidas;

public interface CorrigidasRepository  extends JpaRepository<TarefasCorrigidas, Long>{

}
