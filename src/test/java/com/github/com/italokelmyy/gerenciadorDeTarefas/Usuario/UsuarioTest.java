package com.github.com.italokelmyy.gerenciadorDeTarefas.Usuario;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Usuario;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.UsuarioRepository;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Security.JwtUtil;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Service.UsuarioService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;


public class UsuarioTest {

    @Mock
    private UsuarioRepository repository;
    @Mock
    private JwtUtil jwtUtil;
    @Mock
    private BCryptPasswordEncoder passwordEncoder;
    @Mock
    private AuthenticationManager manager;
    @InjectMocks
    private UsuarioService service;


    @BeforeEach
    void testUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void test_para_quando_cadastro_for_de_sucesso() {
        String senha = "senhaSegura123";
        Usuario usuario = new Usuario(null, "usuarioTest", "teste1@hotmail.com", senha, "USER");

        usuario.setSenha(passwordEncoder.encode(senha));

        Mockito.when(repository.save(Mockito.any(Usuario.class))).thenReturn(usuario);

        ResponseEntity<?> cadastroUser = service.cadastro(usuario);

        Assertions.assertEquals(HttpStatus.OK, cadastroUser.getStatusCode());
        Assertions.assertEquals("Cadastrado com sucesso", cadastroUser.getBody());

        Mockito.verify(repository, Mockito.times(1)).save(usuario);
    }

    @Test
    void test_de_erro_para_quando_ja_estiver_usuario_ja_cadastrado() {
        String usuario = "teste1";
        Usuario usuario1 = new Usuario(null, "usuarioTest", "teste1@hotmail.com", "senha123!", "USER");

        Mockito.when(repository.findByUsuario(usuario)).thenReturn(Optional.of(usuario1));

        Usuario usuario2 = new Usuario();
        usuario2.setUsuario(usuario);
        usuario2.setEmail("teste1@hotmail.com");
        usuario2.setSenha("senha123");
        usuario2.setRole("USER");


        ResponseEntity<?> resposta = service.cadastro(usuario2);
        Assertions.assertEquals(HttpStatus.CONFLICT, resposta.getStatusCode());
        Assertions.assertEquals("Usuário já cadastrado", resposta.getBody());
        Mockito.verify(repository, Mockito.times(1)).findByUsuario(usuario);

    }

    @Test
    void test_de_erro_para_quando_ja_estiver_email_ja_cadastrado() {
        String email = "teste1@hotmail.com";
        Usuario usuario1 = new Usuario(null, "usuarioTest", "teste1@hotmail.com", "senha123!", "USER");

        Mockito.when(repository.findByEmail(email)).thenReturn(Optional.of(usuario1));

        Usuario usuario2 = new Usuario();
        usuario2.setUsuario("usuarioTest");
        usuario2.setEmail(email);
        usuario2.setSenha("senha123");
        usuario2.setRole("USER");


        ResponseEntity<?> resposta = service.cadastro(usuario2);
        Assertions.assertEquals(HttpStatus.CONFLICT, resposta.getStatusCode());
        Assertions.assertEquals("E-mail já cadastrado", resposta.getBody());
        Mockito.verify(repository, Mockito.times(1)).findByEmail(email);
    }

    @Test
    void test_deve_retornar_token_quando_login_for_sucedido() {
        // Arrange
        String username = "teste1";
        String password = "senha123!";
        String role = "USER";
        String expectedToken = "fake-jwt-token";


        Usuario usuario = new Usuario();
        usuario.setUsuario(username);
        usuario.setSenha(password);
        usuario.setRole(role);


        Mockito.when(repository.findByUsuario(usuario.getUsuario())).thenReturn(Optional.of(usuario));
        Mockito.when(jwtUtil.generadorDeKey(Mockito.any(UserDetails.class))).thenReturn(expectedToken);


        ResponseEntity<?> resposta = service.login(usuario);

        Assertions.assertEquals(expectedToken, resposta.getBody());
        Assertions.assertEquals(HttpStatus.OK, resposta.getStatusCode());

        Mockito.verify(repository, Mockito.times(1)).findByUsuario(username);
        Mockito.verify(jwtUtil, Mockito.times(1)).generadorDeKey(Mockito.any(UserDetails.class));
    }


    @Test
    void test_para_quando_usuario_nao_estiver_cadastrado() {
        String username = "teste1";
        String password = "senha123!";
        String role = "USER";


        Usuario usuario = new Usuario();
        usuario.setUsuario(username);
        usuario.setSenha(password);
        usuario.setRole(role);


        Mockito.when(repository.findByUsuario(username)).thenReturn(Optional.empty());
        ResponseEntity<?> resposta = service.login(usuario);

        Assertions.assertEquals(HttpStatus.NOT_FOUND, resposta.getStatusCode());
        Assertions.assertEquals("Usuário não cadastrado", resposta.getBody());

        Mockito.verify(repository, Mockito.times(1)).findByUsuario(username);
    }


    @Test
    void test_Buscar_usuario_cadastrado() {
        String username = "teste1";
        String password = "encodedPassword";
        String role = "USER";

        Usuario usuarioFromDb = new Usuario(1L, username, "test@test.com", password, role);

        Mockito.when(repository.findByUsuario(username)).thenReturn(Optional.of(usuarioFromDb));

        UserDetails userDetails = service.loadUserByUsername(username);


        Assertions.assertNotNull(userDetails);
        Assertions.assertEquals(username, userDetails.getUsername());


        Mockito.verify(repository, Mockito.times(1)).findByUsuario(username);
    }


    @Test
    void test_deve_lancar_excecao_ao_buscar_usuario_inexistente(){
        String username = "usuarioQualquer";

        Mockito.when(repository.findByUsuario(username)).thenReturn(Optional.empty());


        Assertions.assertThrows(UsernameNotFoundException.class, () -> service.loadUserByUsername(username));

        Mockito.verify(repository, Mockito.times(1)).findByUsuario(username);
    }




}
