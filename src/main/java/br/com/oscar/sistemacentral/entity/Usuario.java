package br.com.oscar.sistemacentral.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String login;
    // Guarda a senha já embaralhada pelo BCrypt (nunca a senha pura que o cara digitou)
    private String senhaHash;
    private boolean ativo;
    private LocalDateTime criadoEm;

    // Construtor padrão obrigatório pro JPA; aproveita pra já criar todo usuário novo como "ativo"
    public Usuario() {
        this.ativo = true;
    }

    public Long getId() {
        return this.id;
    }

    public String getLogin() {
        return this.login;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public boolean isAtivo() {
        return this.ativo;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    @PrePersist
    protected void prePersist(){
        if(criadoEm == null){
            this.criadoEm = LocalDateTime.now();
        }
    }

}