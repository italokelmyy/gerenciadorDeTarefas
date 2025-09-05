package com.github.com.italokelmyy.gerenciadorDeTarefas.Tarefa;


import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.TarefaRepository;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Service.TarefaService;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;

public class TarefaTest {

    @Mock
    private TarefaRepository repository;
    @InjectMocks
    private TarefaService service;


    @BeforeEach
    void testUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void test_Deve_Mostrar_Todas_As_Tarefas_Adicionada() {
        Tarefa tarefa1 = new Tarefa(null, "arrumar bug do pix", "Pix nao tá gerando a chave para fazer o pagamento");
        Tarefa tarefa2 = new Tarefa(null, "arrumar responsibilidade da imagem do início do site", "Imagem da página não tá sendo responsivo em outras telas");


        Mockito.when(repository.findAll()).thenReturn(Arrays.asList(tarefa1, tarefa2));
        ResponseEntity<?> tarefas = service.tarefaList();
        Assertions.assertEquals(HttpStatus.OK, tarefas.getStatusCode());
        Mockito.verify(repository, Mockito.times(1)).findAll();
    }

    @Test
    void test_Erro_para_quando_nao_tiver_nenhuma_tarefa_adicionada() {
        Mockito.when(repository.findAll()).thenReturn(Collections.emptyList());

        ResponseEntity<?> tarefas = service.tarefaList();

        Assertions.assertEquals(HttpStatus.NOT_FOUND, tarefas.getStatusCode());
        Assertions.assertEquals("Não tem nenhuma tarefa publicada", tarefas.getBody());
        Mockito.verify(repository, Mockito.times(1)).findAll();
    }

    @Test
    void teste_Pesquisar_tarefa_por_tarefa() {
        String nomeDaTarefa = "arrumar bug do pix";

        Tarefa tarefa = new Tarefa(null, nomeDaTarefa, "Pix nao tá gerando a chave para fazer o pagamento");


        Mockito.when(repository.findByTarefa(nomeDaTarefa)).thenReturn(Optional.of(tarefa));

        ResponseEntity<?> pesquisarPorTarefa = service.pesquisarPorTarefa(nomeDaTarefa);
        Assertions.assertEquals(HttpStatus.OK, pesquisarPorTarefa.getStatusCode());
        Mockito.verify(repository, Mockito.times(1)).findByTarefa(nomeDaTarefa);
    }


    @Test
    void test_Erro_quando_a_pesquisa_pela_tarefa_nao_for_encontrada() {

        String nomeDaTarefa = "não existe";
        Mockito.when(repository.findByTarefa(nomeDaTarefa)).thenReturn(Optional.empty());

        ResponseEntity<?> pesquisarPorTarefa = service.pesquisarPorTarefa(nomeDaTarefa);
        Assertions.assertEquals(HttpStatus.NOT_FOUND, pesquisarPorTarefa.getStatusCode());
        Assertions.assertEquals("Bug não encontrado. Comemore e solte fogos", pesquisarPorTarefa.getBody());
        Mockito.verify(repository, Mockito.times(1)).findByTarefa(nomeDaTarefa);
    }

    @Test
    void test_tarefa_adicionado_com_sucesso() {
        Tarefa tarefa1 = new Tarefa(null, "arrumar bug do pix", "Pix nao tá gerando a chave para fazer o pagamento");


        Mockito.when(repository.save(Mockito.any(Tarefa.class))).thenReturn(tarefa1);
        ResponseEntity<?> tarefas = service.adicionarTarefa(tarefa1);

        Assertions.assertEquals(HttpStatus.OK, tarefas.getStatusCode());
        Assertions.assertEquals("Tarefa adicionado com sucesso", tarefas.getBody());
        Mockito.verify(repository, Mockito.times(1)).save(tarefa1);
    }

    @Test
    void test_para_quando_a_tarefa_for_excluida() {
        Long id = 1L;
        Tarefa tarefa = new Tarefa(id, "arrumar responsibilidade da imagem do início do site", "Imagem da página não tá sendo responsivo em outras telas");

        Mockito.when(repository.findById(id)).thenReturn(Optional.of(tarefa));

        ResponseEntity<?> resposta = service.excluirTarefa(id);

        Assertions.assertEquals(HttpStatus.OK, resposta.getStatusCode());
        Assertions.assertEquals("Tarefa deletado com sucesso", resposta.getBody());

        Mockito.verify(repository, Mockito.times(1)).deleteById(id);
    }

    @Test
    void test_para_quando_a_tarefa_nao_existir() {
        Long id = 1L;
        Mockito.when(repository.findById(id)).thenReturn(Optional.empty());

        ResponseEntity<?> resposta = service.excluirTarefa(id);
        Assertions.assertEquals(HttpStatus.NOT_FOUND, resposta.getStatusCode());
        Assertions.assertEquals("Tarefa não encontrada", resposta.getBody());
    }






}
