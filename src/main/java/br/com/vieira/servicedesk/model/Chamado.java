package br.com.vieira.servicedesk.model;

public class Chamado {

    private final int id;
    private String titulo;
    private String descricao;
    private final Usuario solicitante;
    private StatusChamado status;

    public Chamado(
            int id,
            String titulo,
            String descricao,
            Usuario solicitante
    ) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.solicitante = solicitante;
        this.status = StatusChamado.ABERTO;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public StatusChamado getStatus() {
        return status;
    }

    public void setStatus(StatusChamado status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Chamado{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", solicitante=" + solicitante.getNome() +
                ", status=" + status +
                '}';
    }
}