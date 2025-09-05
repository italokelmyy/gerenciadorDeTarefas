package com.github.com.italokelmyy.gerenciadorDeTarefas.Service;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Configuration.RabbitMQConfig;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.StatusTarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificacaoConsumer {

    private final CorrigidasService service;

    @Autowired
    public NotificacaoConsumer(CorrigidasService service) {
        this.service = service;
    }



    @RabbitListener(queues = RabbitMQConfig.FILA_TAREFA_CONCLUIDA)
    public void consumirMensagemTarefaConcluida(Tarefa corrigidas) {
        System.out.println("======================================================");
        System.out.println("CONSUMIDOR RABBITMQ: Mensagem JSON recebida da fila!");
        System.out.println("Iniciando processo de notificação para tarefa concluída.");
        System.out.println("ID da Tarefa: " + corrigidas.getId());
        System.out.println("Nome da Tarefa: " + corrigidas.getTarefa());
        System.out.println("Simulando envio de e-mail para o responsável...");
        System.out.println("E-mail (simulado) enviado com sucesso!");
        System.out.println("======================================================");

        StatusTarefa status = StatusTarefa.CONCLUIDA;
        service.adicionarBugCorrigido(corrigidas, status);
    }
}
