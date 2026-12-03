package br.com.vieira.servicedesk.service;

import br.com.vieira.servicedesk.model.Chamado;
import br.com.vieira.servicedesk.model.StatusChamado;
import br.com.vieira.servicedesk.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class ChamadoService {

    private final List<Chamado> chamados = new ArrayList<>();
    private int proximoId = 1;

    public Chamado abrirChamado(
            String titulo,
            String descricao,
            Usuario solicitante
    ) {
        titulo = titulo == null ? null : titulo.trim();
        descricao = descricao == null ? null : descricao.trim();

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException(
                    "O título do chamado não pode ser nulo ou vazio."
            );
        }

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException(
                    "A descrição do chamado não pode ser nula ou vazia."
            );
        }

        if (solicitante == null) {
            throw new IllegalArgumentException(
                    "O solicitante do chamado não pode ser nulo."
            );
        }

        for (Chamado chamado : chamados) {
            boolean mesmoTitulo =
                    chamado.getTitulo().equalsIgnoreCase(titulo);

            boolean mesmoSolicitante =
                    chamado.getSolicitante().getId() == solicitante.getId();

            if (mesmoTitulo && mesmoSolicitante) {
                throw new IllegalArgumentException(
                        "Já existe um chamado com este título para o mesmo solicitante."
                );
            }
        }

        Chamado chamado = new Chamado(
                proximoId,
                titulo,
                descricao,
                solicitante
        );

        chamados.add(chamado);
        proximoId++;

        return chamado;
    }

    public List<Chamado> listarTodos() {
        return List.copyOf(chamados);
    }

    public Chamado buscarPorId(int id) {
        for (Chamado chamado : chamados) {
            if (chamado.getId() == id) {
                return chamado;
            }
        }

        return null;
    }

    public Chamado alterarStatus(
            int idChamado,
            StatusChamado novoStatus
    ) {
        Chamado chamado = buscarPorId(idChamado);

        if (chamado == null) {
            throw new IllegalArgumentException(
                    "Chamado não encontrado."
            );
        }

        if (novoStatus == null) {
            throw new IllegalArgumentException(
                    "O novo status não pode ser nulo."
            );
        }

        chamado.setStatus(novoStatus);

        return chamado;
    }
}
