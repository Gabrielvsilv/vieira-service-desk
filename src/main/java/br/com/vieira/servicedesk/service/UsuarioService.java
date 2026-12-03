package br.com.vieira.servicedesk.service;

import br.com.vieira.servicedesk.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class UsuarioService {

    private final List<Usuario> usuarios = new ArrayList<>();
    private int proximoId = 1;

    public Usuario cadastrar(String nome, String email) {
        nome = nome == null ? null : nome.trim();
        email = email == null ? null : email.trim();

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do usuário não pode ser nulo ou vazio."
            );
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "O e-mail do usuário não pode ser nulo ou vazio."
            );
        }

        if (!email.matches("[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*"
                + "@(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
                + "[A-Za-z]{2,63}")) {
            throw new IllegalArgumentException(
                    "O e-mail do usuário deve ser válido."
            );
        }


        for (Usuario usuario : usuarios){
            if(usuario.getEmail().equalsIgnoreCase(email)){
                throw new IllegalArgumentException(
                        "Já existe um usuário cadastrado com este e-mail."
                );
            }
        }
        Usuario usuario = new Usuario(proximoId, nome, email);

        usuarios.add(usuario);
        proximoId++;

        return usuario;
    }

    public List<Usuario> listarTodos() {
        return List.copyOf(usuarios);
    }

    public Usuario buscarPorId(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }

        return null;
    }
}
