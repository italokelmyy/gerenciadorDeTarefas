package com.github.com.italokelmyy.gerenciadorDeTarefas.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.Objects;

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    @NotNull(message = "Usuário é obrigatório")
    private String usuario;
    @Column(unique = true)
    @NotNull(message = "E-mail é obrigatório")
    @Pattern(regexp = "^[A-Za-z0-9!_]+@[A-Za-z]{3,10}+\\.[A-Za-z]{2,5}$",message = "Exemplo correto: exemploemail@hotmail.com")
    private String email;
    @NotNull(message = "Senha é obrigatória")
    @Size(min = 8, max = 255, message = "Senha com no mínimo 8 caracteres")
    private String senha;
    @NotNull(message = "Role é obrigatório")
    private String role;


    public Usuario() {

    }

    public Usuario(Long id, String usuario, String email, String senha, String role) {
        this.id = id;
        this.usuario = usuario;
        this.email = email;
        this.senha = senha;
        this.role = role;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario1 = (Usuario) o;
        return Objects.equals(getId(), usuario1.getId()) && Objects.equals(getUsuario(), usuario1.getUsuario());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getUsuario());
    }
}
