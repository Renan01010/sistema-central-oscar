package br.com.oscar.sistemacentral.dto.request;

public class VotoRequest {
    private long usuarioId;
    private Integer valorToken;
    private String filmeId;
    private String diretorId;

    public VotoRequest(long usuarioId, Integer valorToken, String filmeId, String diretorId) {
        this.usuarioId = usuarioId;
        this.valorToken = valorToken;
        this.filmeId = filmeId;
        this.diretorId = diretorId;
    }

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
