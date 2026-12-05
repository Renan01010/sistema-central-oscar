package br.com.oscar.sistemacentral.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

// @Entity avisa o JPA/Hibernate que essa classe representa uma tabela no banco de dados
@Entity
// Define o nome exato da tabela lá no banco ("tokens")
@Table(name = "tokens")
public class Token {
    // @Id marca a chave primária e o IDENTITY faz o banco gerar o número sozinho (auto-incremento: 1, 2, 3...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacionamento N:1 — vários tokens podem pertencer ao mesmo usuário
    // @JoinColumn cria a chave estrangeira "usuario_id" nessa tabela apontando pra tabela de usuários
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private Integer valor;
    private LocalDateTime criadoEm;
    // Todo token já nasce marcado como não usado (false)
    private Boolean utilizado = false;

    // Construtor vazio obrigatório pro JPA conseguir recriar o objeto quando lê uma linha do banco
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

    // Gatilho automático: roda sozinho um milissegundo antes de salvar um token novo no banco pra preencher a data/hora atual
    @PrePersist
    protected void perPersist(){
        if(criadoEm == null) {
            this.criadoEm = LocalDateTime.now();
        }
    }

}