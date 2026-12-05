package br.com.oscar.sistemacentral.dto.request;

// DTO que funciona como o "pacote" de dados que o app Android manda no POST na hora de confirmar o voto
public class VotoRequest {
    private long usuarioId;
    // Usa Integer (objeto) em vez de int (primitivo) pra conseguir detectar se o campo veio nulo no JSON em vez de virar 0 sozinho
    private Integer valorToken;
    private String filmeId;
    private String diretorId;

    // Construtor completo pra quando a gente quiser criar esse objeto na mão no código
    public VotoRequest(long usuarioId, Integer valorToken, String filmeId, String diretorId) {
        this.usuarioId = usuarioId;
        this.valorToken = valorToken;
        this.filmeId = filmeId;
        this.diretorId = diretorId;
    }

    // Construtor vazio obrigatório pro Spring/Jackson conseguir montar esse objeto a partir do JSON recebido
    public VotoRequest() {
    }

    public long getUsuarioId() {
        return usuarioId;
    }

    public Integer getValorToken() {
        return valorToken;
    }

    public String getFilmeId() {
        return filmeId;
    }

    public String getDiretorId() {
        return diretorId;
    }

    public void setUsuarioId(long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setValorToken(Integer valorToken) {
        this.valorToken = valorToken;
    }

    public void setFilmeId(String filmeId) {
        this.filmeId = filmeId;
    }

    public void setDiretorId(String diretorId) {
        this.diretorId = diretorId;
    }
}