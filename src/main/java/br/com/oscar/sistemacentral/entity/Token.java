package br.com.oscar.sistemacentral.entity;

import jakarta.persistence.PrePersist;

import java.time.LocalDateTime;

public class Token {
    private Long id;
    private Usuario usuario;
    private Integer valor;
    private LocalDateTime criadoEm;
    private Boolean utilizdo;

    public Token() {
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Integer getValor() {
        return valor;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public Boolean getUtilizdo() {
        return utilizdo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setValor(Integer valor) {
        this.valor = valor;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public void setUtilizdo(Boolean utilizdo) {
        this.utilizdo = utilizdo;
    }

    @PrePersist
    protected void perPersist(){
        if(criadoEm == null) {
            this.criadoEm = LocalDateTime.now();
        }
    }

}
