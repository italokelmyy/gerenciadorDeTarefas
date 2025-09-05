package com.github.com.italokelmyy.gerenciadorDeTarefas.Usuario;


import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Usuario;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.UsuarioRepository;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Service.UsuarioService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;


@SpringBootTest
@ActiveProfiles("test")
public class UsuarioIntegrationTest {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioService service;


    @AfterEach
    void tearDown() {
        repository.deleteAll();
    }

    @Test
    void test_usuarioCadastradoComSucesso() {
        Usuario usuarioCadastrado = new Usuario();
        usuarioCadastrado.setUsuario("teste1");
        usuarioCadastrado.setEmail("teste1@hotmail.com");
        usuarioCadastrado.setSenha(passwordEncoder.encode("senha123!"));
        usuarioCadastrado.setRole("USER");

        ResponseEntity<?> resposta = service.cadastro(usuarioCadastrado);

        Assertions.assertEquals(HttpStatus.OK, resposta.getStatusCode());
        Assertions.assertEquals("Cadastrado com sucesso", resposta.getBody());
    }


    @Test
    void test_erroAoCadastrarUmUsuarioJaExistente() {
        Usuario usuarioCadastrado = new Usuario();
        usuarioCadastrado.setUsuario("teste1");
        usuarioCadastrado.setEmail("teste1@hotmail.com");
        usuarioCadastrado.setSenha(passwordEncoder.encode("senha123!"));
        usuarioCadastrado.setRole("USER");
        repository.save(usuarioCadastrado);

        Usuario erroDeCadastradoUsername = new Usuario();
        erroDeCadastradoUsername.setUsuario(usuarioCadastrado.getUsuario());
        erroDeCadastradoUsername.setEmail("teste2@hotmail.com");
        erroDeCadastradoUsername.setSenha(passwordEncoder.encode("senha123!"));
        erroDeCadastradoUsername.setRole("USER");

        Assertions.assertThrows(DataIntegrityViolationException.class, () -> repository.saveAndFlush(erroDeCadastradoUsername));
    }

    @Test
    void test_erroAoCadastrarUmEmailJaExistente() {
        Usuario usuarioCadastrado = new Usuario();
        usuarioCadastrado.setUsuario("teste1");
        usuarioCadastrado.setEmail("teste1@hotmail.com");
        usuarioCadastrado.setSenha(passwordEncoder.encode("senha123!"));
        usuarioCadastrado.setRole("USER");
        repository.save(usuarioCadastrado);

        Usuario erroDeCadastradoEmail = new Usuario();
        erroDeCadastradoEmail.setUsuario("teste1");
        erroDeCadastradoEmail.setEmail(usuarioCadastrado.getEmail());
        erroDeCadastradoEmail.setSenha(passwordEncoder.encode("senha123!"));
        erroDeCadastradoEmail.setRole("USER");

        Assertions.assertThrows(DataIntegrityViolationException.class, () -> repository.saveAndFlush(erroDeCadastradoEmail));
    }

    @Test
    void test_sucessoAoFazerLogin() {

        String username = "teste1";
        String password = "senha123!";

        Usuario usuarioCadastrado = new Usuario();
        usuarioCadastrado.setUsuario(username);
        usuarioCadastrado.setEmail("teste1@hotmail.com");
        usuarioCadastrado.setSenha(passwordEncoder.encode(password));
        usuarioCadastrado.setRole("USER");
        repository.save(usuarioCadastrado);

        Usuario usuarioLogin = new Usuario();
        usuarioLogin.setUsuario(username);
        usuarioLogin.setSenha(password);


        ResponseEntity<?> login = service.login(usuarioLogin);

        Assertions.assertEquals(HttpStatus.OK, login.getStatusCode());
        Assertions.assertNotNull(login.getBody(), "O Corpo da resposta (token JWT) não deve ser nulo");
    }


    @Test
    void test_loadUserByUsername(){
        String username = "teste1";

        Usuario usuarioCadastrado = new Usuario();
        usuarioCadastrado.setUsuario(username);
        usuarioCadastrado.setEmail("teste1@hotmail.com");
        usuarioCadastrado.setSenha(passwordEncoder.encode("senha123!"));
        usuarioCadastrado.setRole("USER");
        repository.save(usuarioCadastrado);

        UserDetails usuario = service.loadUserByUsername(username);
        Assertions.assertEquals("teste1", usuario.getUsername());
    }


}