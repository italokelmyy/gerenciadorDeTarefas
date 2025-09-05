package com.github.com.italokelmyy.gerenciadorDeTarefas.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "tarefas_corrigidas")
public class TarefasCorrigidas {
    @Id
    private Long id;
    @NotNull
    private String tarefa;
    @NotNull
    @Column(length = 1500)
    private String descricao;
    @Enumerated(EnumType.STRING)
    private StatusTarefa status;
    public TarefasCorrigidas() {

    }

    public TarefasCorrigidas(Long id, String tarefa, String descricao) {
        this.id = id;
        this.tarefa = tarefa;
        this.descricao = descricao;
        this.status = StatusTarefa.CONCLUIDA;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTarefa() {
        return tarefa;
    }

    public void setTarefa(String tarefa) {
        this.tarefa = tarefa;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }
}
