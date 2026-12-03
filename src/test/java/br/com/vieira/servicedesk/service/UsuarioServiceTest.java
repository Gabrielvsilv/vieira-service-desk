package br.com.vieira.servicedesk.service;

import br.com.vieira.servicedesk.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UsuarioServiceTest {

    @Test
    void deveRejeitarEmailSemUsuarioEDominioValido() {
        UsuarioService service = new UsuarioService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrar("Gabriel", "@.")
        );
    }

    @Test
    void deveRejeitarEmailDuplicadoMesmoComEspacosNasExtremidades() {
        UsuarioService service = new UsuarioService();
        Usuario usuario = service.cadastrar(" Gabriel ", " gabriel@email.com ");

        assertEquals("Gabriel", usuario.getNome());
        assertEquals("gabriel@email.com", usuario.getEmail());
        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrar("Outro usuario", " Gabriel@EMAIL.com ")
        );
        assertEquals(1, service.listarTodos().size());
    }

    @Test
    void deveCadastrarUsuarioComDadosValidos() {
        UsuarioService service = new UsuarioService();

        Usuario usuario = service.cadastrar("Gabriel", "gabriel@email.com");

        assertEquals(1, usuario.getId());
        assertEquals("Gabriel", usuario.getNome());
        assertEquals("gabriel@email.com", usuario.getEmail());
    }

    @Test
    void naoDeveCadastrarUsuarioComNomeVazio() {
        UsuarioService service = new UsuarioService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrar("", "gabriel@email.com")
        );
    }

    @Test
    void naoDeveCadastrarEmailDuplicadoMesmoComMaiusculasEMinusculas() {
        UsuarioService service = new UsuarioService();
        service.cadastrar("Gabriel", "gabriel@email.com");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrar("Outro usuario", "gabriel@email.com")
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrar("Outro usuario", "Gabriel@EMAIL.com")
        );
    }
}
