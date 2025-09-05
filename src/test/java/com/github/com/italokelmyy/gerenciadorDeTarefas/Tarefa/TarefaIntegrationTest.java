package com.github.com.italokelmyy.gerenciadorDeTarefas.Tarefa;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.TarefaRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TarefaIntegrationTest {

    @Autowired
    private TestEntityManager manager;
    @Autowired
    private TarefaRepository repository;


    @AfterEach
    void testEach() {
        manager.clear();
    }


    @Test
    void test_para_adicionar_tarefa_no_banco_de_dados() {

        Tarefa tarefa = new Tarefa();
        tarefa.setTarefa("Botão do se inscreva-se");
        tarefa.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");


        Tarefa savedTarefa = repository.save(tarefa);

        Assertions.assertNotNull(savedTarefa.getId());
        Assertions.assertEquals("Botão do se inscreva-se", savedTarefa.getTarefa());
        Assertions.assertEquals("Corriga o botao do para se inscrever no site não está indo para o site de inscrição", savedTarefa.getDescricao());
    }


    @Test
    void test_para_mostrar_todas_as_tarefas_adicionadas() {

        Tarefa tarefa1 = new Tarefa();
        tarefa1.setTarefa("Botão do se inscreva-se");
        tarefa1.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        manager.persist(tarefa1);

        Tarefa tarefa2 = new Tarefa();
        tarefa2.setTarefa("Erro de conexão com banco de dados");
        tarefa2.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        manager.persist(tarefa2);
        manager.flush();

        List<Tarefa> tarefas = repository.findAll();

        Assertions.assertEquals(2, tarefas.size());
    }

    @Test
    void test_erro_para_nao_tiver_tarefa_adicionada() {
        List<Tarefa> tarefas = repository.findAll();
        Assertions.assertTrue(tarefas.isEmpty());
    }


    @Test
    void test_para_pesquisar_tarefa_por_nome() {

        Tarefa tarefa1 = new Tarefa();
        tarefa1.setTarefa("Botão do se inscreva-se");
        tarefa1.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        manager.persist(tarefa1);
        manager.flush();

        Optional<Tarefa> pesquisarPorNome = repository.findByTarefa(tarefa1.getTarefa());

        Assertions.assertTrue(pesquisarPorNome.isPresent());
        Assertions.assertEquals("Botão do se inscreva-se", pesquisarPorNome.get().getTarefa());
    }

    @Test
    void test_erro_para_quando_nao_encontrar_o_bug_pesquisado() {

        String tarefa = "Botão do se inscreva-se";

        Optional<Tarefa> pesquisaVazia = repository.findByTarefa(tarefa);

        Assertions.assertFalse(pesquisaVazia.isPresent());
    }

    @Test
    void test_para_quando_excluir_a_tarefa() {

        Tarefa tarefa1 = new Tarefa();
        tarefa1.setTarefa("Botão do se inscreva-se");
        tarefa1.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        Tarefa persistedTarefa = manager.persist(tarefa1);
        manager.flush();


        repository.deleteById(persistedTarefa.getId());

        Tarefa deletedTarefa = manager.find(Tarefa.class, persistedTarefa.getId());
        Assertions.assertNull(deletedTarefa);
    }

    @Test
    void test_para_quando_id_da_tarefa_nao_for_encontrado() {
        Long idTarefa = 1L;
        Optional<Tarefa> id = repository.findById(idTarefa);

        Assertions.assertFalse(id.isPresent());
    }







}
