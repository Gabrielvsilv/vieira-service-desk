package br.com.vieira.servicedesk.service;

import br.com.vieira.servicedesk.model.Chamado;
import br.com.vieira.servicedesk.model.StatusChamado;
import br.com.vieira.servicedesk.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChamadoServiceTest {

    @Test
    void deveRejeitarTituloDuplicadoMesmoComEspacosParaMesmoSolicitante() {
        ChamadoService service = new ChamadoService();
        Usuario solicitante = new Usuario(1, "Gabriel", "gabriel@email.com");
        Chamado chamado = service.abrirChamado(
                " Impressora ", " Falha de impressao ", solicitante
        );

        assertEquals("Impressora", chamado.getTitulo());
        assertEquals("Falha de impressao", chamado.getDescricao());
        assertThrows(
                IllegalArgumentException.class,
                () -> service.abrirChamado(
                        " Impressora ", "Mesmo problema", solicitante
                )
        );
        assertEquals(1, service.listarTodos().size());
    }

    @Test
    void deveAbrirChamadoComStatusAberto() {
        ChamadoService service = new ChamadoService();

        Usuario solicitante = new Usuario(
                1,
                "Gabriel",
                "gabriel@email.com"
        );

        Chamado chamado = service.abrirChamado(
                "Computador não inicia",
                "O computador não está ligando.",
                solicitante
        );

        assertEquals(1, chamado.getId());
        assertEquals(StatusChamado.ABERTO, chamado.getStatus());
    }

    @Test
    void naoDeveAbrirChamadoSemTitulo() {
        ChamadoService service = new ChamadoService();

        Usuario solicitante = new Usuario(
                1,
                "Gabriel",
                "gabriel@email.com"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.abrirChamado(
                        "",
                        "Descrição do problema",
                        solicitante
                )
        );
    }

    @Test
    void deveAlterarStatusDoChamado() {
        ChamadoService service = new ChamadoService();

        Usuario solicitante = new Usuario(
                1,
                "Gabriel",
                "gabriel@email.com"
        );

        Chamado chamado = service.abrirChamado(
                "Erro na impressora",
                "A impressora não está imprimindo.",
                solicitante
        );

        service.alterarStatus(
                chamado.getId(),
                StatusChamado.RESOLVIDO
        );

        assertEquals(
                StatusChamado.RESOLVIDO,
                chamado.getStatus()
        );
    }
}
