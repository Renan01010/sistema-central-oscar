package br.com.oscar.sistemacentral.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "votos")
public class Voto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacionamento 1:1 — garante no banco que cada usuário só pode ter UM registro de voto vinculado a ele
    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // Relacionamento 1:1 — amarra esse voto ao token exato que foi usado para validar a votação (um token = um voto)
    @OneToOne
    @JoinColumn(name = "token_id")
    private Token token;

    // Guarda só o ID de texto que veio do JSON externo (não tem @ManyToOne porque os filmes e diretores não ficam nas tabelas desse banco)
    private String filmeId;
    private String diretorId;
    private LocalDateTime criadoEm;

    public Voto() {
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Token getToken() {
        return token;
    }

    public String getFilmeId() {
        return filmeId;
    }

    public String getDiretorId() {
        return diretorId;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setToken(Token token) {
        this.token = token;
    }

    public void setFilmeId(String filmeId) {
        this.filmeId = filmeId;
    }

    public void setDiretorId(String diretorId) {
        this.diretorId = diretorId;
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