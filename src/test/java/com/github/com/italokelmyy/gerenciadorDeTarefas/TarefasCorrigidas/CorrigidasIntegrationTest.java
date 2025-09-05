package com.github.com.italokelmyy.gerenciadorDeTarefas.TarefasCorrigidas;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Tarefa;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.TarefasCorrigidas;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.CorrigidasRepository;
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
public class CorrigidasIntegrationTest {


    @Autowired
    private TestEntityManager manager;
    @Autowired
    private TarefaRepository tarefaRepository;
    @Autowired
    private CorrigidasRepository corrigidasRepository;


    @AfterEach
    void testAfter() {
        manager.clear();
    }

    @Test
    void deveAdicionarTarefaCorrigidaComSucesso() {

        Tarefa tarefa1 = new Tarefa();
        tarefa1.setTarefa("Botão do se inscreva-se");
        tarefa1.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        manager.persist(tarefa1);
        manager.flush();

        Optional<Tarefa> findById = tarefaRepository.findById(tarefa1.getId());

        Assertions.assertTrue(findById.isPresent());

        Tarefa tarefaAdicionada = findById.get();
        TarefasCorrigidas corrigidas = new TarefasCorrigidas(
                tarefaAdicionada.getId(),
                tarefaAdicionada.getTarefa(),
                tarefaAdicionada.getDescricao()
        );
        manager.persist(corrigidas);
        Assertions.assertNotNull(corrigidas.getId());
        Assertions.assertEquals("Botão do se inscreva-se", corrigidas.getTarefa());
        Assertions.assertEquals("Corriga o botao do para se inscrever no site não está indo para o site de inscrição", corrigidas.getDescricao());
    }


    @Test
    void test_avisoParaQuandoNaoTiverTarefaCorrigidaAdicionada() {

        Long idNaoEncontrado = 5L;
        Optional<Tarefa> findById = tarefaRepository.findById(idNaoEncontrado);

        Assertions.assertFalse(findById.isPresent());
    }

    @Test
    void test_mostrarTodasAsTarefasCorrigidasAdicionadas() {
        TarefasCorrigidas tarefa1 = new TarefasCorrigidas();
        tarefa1.setId(1L);
        tarefa1.setTarefa("Botão do se inscreva-se");
        tarefa1.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        manager.persist(tarefa1);

        TarefasCorrigidas tarefa2 = new TarefasCorrigidas();
        tarefa2.setId(2L);
        tarefa2.setTarefa("Erro de conexão com banco de dados");
        tarefa2.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        manager.persist(tarefa2);
        manager.flush();


        List<TarefasCorrigidas> tarefas = corrigidasRepository.findAll();
        Assertions.assertEquals(2, tarefas.size());
    }


    @Test
    void test_avisoParaQuandoNaoTiverNenhumaTarefaCorrigida() {

        List<TarefasCorrigidas> findById = corrigidasRepository.findAll();
        Assertions.assertTrue(findById.isEmpty());
    }


    @Test
    void test_excluirTarefaAdicionadoPeloId() {
        TarefasCorrigidas tarefa1 = new TarefasCorrigidas();
        tarefa1.setId(1L);
        tarefa1.setTarefa("Botão do se inscreva-se");
        tarefa1.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        manager.persist(tarefa1);

        TarefasCorrigidas tarefa2 = new TarefasCorrigidas();
        tarefa2.setId(2L);
        tarefa2.setTarefa("Erro de conexão com banco de dados");
        tarefa2.setDescricao("Corriga o botao do para se inscrever no site não está indo para o site de inscrição");
        TarefasCorrigidas deletFindId = manager.persist(tarefa2);
        manager.flush();

        corrigidasRepository.deleteById(deletFindId.getId());

       TarefasCorrigidas deletado = manager.find(TarefasCorrigidas.class, deletFindId.getId());
       Assertions.assertNull(deletado);
    }


    @Test
    void test_erroParaQuandoSelecionarUmIdQueNaoTaNoBancoDeDados(){
        Long id = 443L;
        Optional<TarefasCorrigidas>idNaoEncontrado = corrigidasRepository.findById(id);
        Assertions.assertFalse(idNaoEncontrado.isPresent());
    }


}
