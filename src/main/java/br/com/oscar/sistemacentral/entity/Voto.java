package br.com.oscar.sistemacentral.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "votos")
public class Voto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    @OneToOne
    @JoinColumn(name = "token_id")
    private Token token;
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
