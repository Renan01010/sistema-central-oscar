package br.com.oscar.sistemacentral.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tokens")
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    private Integer valor;
    private LocalDateTime criadoEm;
    private Boolean utilizado = false;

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

    public Boolean getUtilizado() {
        return utilizado;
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

    public void setUtilizado(Boolean utilizado) {
        this.utilizado = utilizado;
    }

    @PrePersist
    protected void perPersist(){
        if(criadoEm == null) {
            this.criadoEm = LocalDateTime.now();
        }
    }

}
