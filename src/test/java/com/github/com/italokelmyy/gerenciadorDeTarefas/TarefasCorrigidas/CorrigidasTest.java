package com.github.com.italokelmyy.gerenciadorDeTarefas.TarefasCorrigidas;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Configuration.RabbitMQConfig;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.StatusTarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.TarefasCorrigidas;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.CorrigidasRepository;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.TarefaRepository;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Service.CorrigidasService;
import com.mysql.cj.protocol.Message;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.Arrays;
import java.util.Optional;

public class CorrigidasTest {
    @Mock
    private TarefaRepository tarefaRepository;
    @Mock
    private CorrigidasRepository corrigidasRepository;
    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private CorrigidasService service;


    @BeforeEach
    void testUp() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void test_para_adicionar_tarefa_corrigida() {
        Long id = 1L;
        StatusTarefa status = StatusTarefa.CONCLUIDA;
        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setTarefa("arrumar bug do pix");
        tarefa.setDescricao("Pix nao tá gerando a chave para fazer o pagamento");

        Mockito.when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));

        TarefasCorrigidas tarefasCorrigidas = new TarefasCorrigidas();
        tarefasCorrigidas.setId(id);
        tarefasCorrigidas.setTarefa(tarefa.getTarefa());
        tarefasCorrigidas.setDescricao(tarefa.getDescricao());

        Mockito.when(corrigidasRepository.save(Mockito.any(TarefasCorrigidas.class))).thenReturn(tarefasCorrigidas);


        ResponseEntity<?> resposta = service.adicionarBugCorrigido(tarefa, status);

        Assertions.assertEquals(HttpStatus.OK, resposta.getStatusCode());
        Assertions.assertEquals("Tarefa corrigida adicionado com sucesso", resposta.getBody());


        Mockito.verify(tarefaRepository, Mockito.times(1)).findById(tarefa.getId());
        Mockito.verify(corrigidasRepository, Mockito.times(1)).save(Mockito.any(TarefasCorrigidas.class));
        Mockito.verify(rabbitTemplate, Mockito.times(1))
                .convertAndSend(Mockito.eq(RabbitMQConfig.FILA_TAREFA_CONCLUIDA), Mockito.any(Tarefa.class));
    }


    @Test
    void test_para_quando_nao_tiver_tarefa_adicionada() {
        StatusTarefa statusTarefa = StatusTarefa.PENDENTE;
        Tarefa tarefa = new Tarefa(1L, "arrumar bug do pix", "Pix nao tá gerando a chave para fazer o pagamento");

        Mockito.when(tarefaRepository.findById(tarefa.getId())).thenReturn(Optional.empty());

        ResponseEntity<?> resposta = service.adicionarBugCorrigido(tarefa, statusTarefa);

        Assertions.assertEquals(HttpStatus.NOT_FOUND, resposta.getStatusCode());
        Assertions.assertEquals("Tarefa não encontrada", resposta.getBody());

        Mockito.verify(tarefaRepository, Mockito.times(1)).findById(tarefa.getId());
    }


    @Test
    void test_para_mostrar_tarefas_corrigidas_adicionadas() {

        TarefasCorrigidas tarefa1 = new TarefasCorrigidas(1L, "arrumar bug do pix", "Pix nao tá gerando a chave para fazer o pagamento");
        TarefasCorrigidas tarefa2 = new TarefasCorrigidas(2L, "arrumar responsibilidade da imagem do início do site", "Imagem da página não tá sendo responsivo em outras telas");


        Mockito.when(corrigidasRepository.findAll()).thenReturn(Arrays.asList(tarefa1, tarefa2));

        ResponseEntity<?> corrigidas = service.mostrarTarefasCorrigidas();

        Assertions.assertEquals(HttpStatus.OK, corrigidas.getStatusCode());
        Mockito.verify(corrigidasRepository, Mockito.times(1)).findAll();
    }

    @Test
    void test_para_excluir_tarefa() {
        TarefasCorrigidas tarefa1 = new TarefasCorrigidas(1L, "arrumar bug do pix", "Pix nao tá gerando a chave para fazer o pagamento");
        TarefasCorrigidas tarefa2 = new TarefasCorrigidas(2L, "arrumar responsibilidade da imagem do início do site", "Imagem da página não");

        Mockito.when(corrigidasRepository.findById(tarefa2.getId())).thenReturn(Optional.of(tarefa2));

        ResponseEntity<?> resposta = service.excluirTarefa(tarefa2);
        Assertions.assertEquals("Tarefa excluida com sucesso", resposta.getBody());

        Mockito.verify(corrigidasRepository, Mockito.times(1)).deleteById(tarefa2.getId());
    }


    @Test
    void test_de_erro_para_quando_o_id_da_tarefa_nao_for_encontrado() {
        Long id = 1L;
        Mockito.when(corrigidasRepository.findById(id)).thenReturn(Optional.empty());

        TarefasCorrigidas tarefasCorrigidas = new TarefasCorrigidas();
        tarefasCorrigidas.setId(id);

        ResponseEntity<?> resposta = service.excluirTarefa(tarefasCorrigidas);

        Assertions.assertEquals(HttpStatus.NOT_FOUND, resposta.getStatusCode());
        Assertions.assertEquals("Tarefa não encontrada", resposta.getBody());

        Mockito.verify(corrigidasRepository, Mockito.times(1)).findById(id);
    }


}
