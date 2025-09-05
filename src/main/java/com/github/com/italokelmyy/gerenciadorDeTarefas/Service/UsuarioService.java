package com.github.com.italokelmyy.gerenciadorDeTarefas.Service;

import com.github.com.italokelmyy.gerenciadorDeTarefas.Entity.Usuario;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Repository.UsuarioRepository;
import com.github.com.italokelmyy.gerenciadorDeTarefas.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;


@Service
public class UsuarioService implements UserDetailsService {
    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtUtil jwtUtil;

    @Autowired
    public UsuarioService(UsuarioRepository repository, @Lazy BCryptPasswordEncoder passwordEncoder, @Lazy AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }


    public ResponseEntity<?> cadastro(Usuario usuario) {

        if (repository.findByUsuario(usuario.getUsuario()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Usuário já cadastrado");
        } else if (repository.findByEmail(usuario.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("E-mail já cadastrado");
        }

        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        repository.save(usuario);
        return ResponseEntity.ok("Cadastrado com sucesso");
    }


    public ResponseEntity<?> login(Usuario usuario) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(usuario.getUsuario(), usuario.getSenha())
        );

        Optional<Usuario> login = repository.findByUsuario(usuario.getUsuario());

        if (login.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuário não cadastrado");
        }

        Usuario usuario1 = login.get();

        UserDetails user = User.builder()
                .username(usuario1.getUsuario())
                .password(usuario1.getSenha())
                .roles(usuario1.getRole())
                .build();

        return ResponseEntity.ok(jwtUtil.generadorDeKey(user));
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuario usuario = repository.findByUsuario(username).orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return User.builder()
                .username(usuario.getUsuario())
                .password(usuario.getSenha())
                .roles(usuario.getRole())
                .build();


    }


}
