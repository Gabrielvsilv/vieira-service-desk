package br.com.vieira.servicedesk;

import br.com.vieira.servicedesk.model.Chamado;
import br.com.vieira.servicedesk.model.StatusChamado;
import br.com.vieira.servicedesk.model.Usuario;
import br.com.vieira.servicedesk.service.ChamadoService;
import br.com.vieira.servicedesk.service.UsuarioService;

import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UsuarioService usuarioService = new UsuarioService();
        ChamadoService chamadoService = new ChamadoService();

        int opcao = -1;

        do {
            System.out.println();
            System.out.println("===== VIEIRA SERVICE DESK =====");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Abrir chamado");
            System.out.println("3 - Listar chamados");
            System.out.println("4 - Listar usuários");
            System.out.println("5 - Alterar status do chamado");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Insira apenas valores numéricos.");
                continue;
            }

            switch (opcao) {
                case 1: {
                    System.out.print("Digite o nome do usuário: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite o e-mail do usuário: ");
                    String email = scanner.nextLine();

                    try {
                        Usuario usuarioCadastrado =
                                usuarioService.cadastrar(nome, email);

                        System.out.println(
                                "Usuário cadastrado com sucesso: " +
                                        usuarioCadastrado
                        );
                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Erro ao cadastrar usuário: " +
                                        e.getMessage()
                        );
                    }

                    break;
                }

                case 2: {
                    System.out.print("Digite o ID do solicitante: ");

                    int idSolicitante;

                    try {
                        idSolicitante =
                                Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("O ID deve ser um número.");
                        break;
                    }

                    Usuario solicitante =
                            usuarioService.buscarPorId(idSolicitante);

                    if (solicitante == null) {
                        System.out.println("Usuário não encontrado.");
                        break;
                    }

                    System.out.print("Digite o título do chamado: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Digite a descrição do chamado: ");
                    String descricao = scanner.nextLine();

                    try {
                        Chamado chamadoAberto =
                                chamadoService.abrirChamado(
                                        titulo,
                                        descricao,
                                        solicitante
                                );

                        System.out.println(
                                "Chamado aberto com sucesso: " +
                                        chamadoAberto
                        );
                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Erro ao abrir chamado: " +
                                        e.getMessage()
                        );
                    }

                    break;
                }

                case 3: {
                    List<Chamado> chamados =
                            chamadoService.listarTodos();

                    if (chamados.isEmpty()) {
                        System.out.println(
                                "Nenhum chamado cadastrado."
                        );
                    } else {
                        System.out.println(
                                "===== CHAMADOS CADASTRADOS ====="
                        );

                        for (Chamado chamado : chamados) {
                            System.out.println(chamado);
                        }
                    }

                    break;
                }

                case 4: {
                    List<Usuario> usuarios =
                            usuarioService.listarTodos();

                    if (usuarios.isEmpty()) {
                        System.out.println(
                                "Nenhum usuário cadastrado."
                        );
                    } else {
                        System.out.println(
                                "===== USUÁRIOS CADASTRADOS ====="
                        );

                        for (Usuario usuario : usuarios) {
                            System.out.println(usuario);
                        }
                    }

                    break;
                }

                case 5: {
                    System.out.print("Digite o ID do chamado: ");

                    int idChamado;

                    try {
                        idChamado =
                                Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println(
                                "O ID deve ser um número."
                        );
                        break;
                    }

                    System.out.println("===== NOVO STATUS =====");
                    System.out.println("1 - ABERTO");
                    System.out.println("2 - EM ANDAMENTO");
                    System.out.println("3 - RESOLVIDO");
                    System.out.println("4 - FECHADO");
                    System.out.print("Escolha o novo status: ");

                    int opcaoStatus;

                    try {
                        opcaoStatus =
                                Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println(
                                "A opção do status deve ser um número."
                        );
                        break;
                    }

                    StatusChamado novoStatus = switch (opcaoStatus) {
                        case 1 -> StatusChamado.ABERTO;
                        case 2 -> StatusChamado.EM_ANDAMENTO;
                        case 3 -> StatusChamado.RESOLVIDO;
                        case 4 -> StatusChamado.FECHADO;
                        default -> null;
                    };

                    if (novoStatus == null) {
                        System.out.println("Status inválido.");
                        break;
                    }

                    try {
                        Chamado chamadoAtualizado =
                                chamadoService.alterarStatus(
                                        idChamado,
                                        novoStatus
                                );

                        System.out.println(
                                "Status alterado com sucesso: " +
                                        chamadoAtualizado
                        );
                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Erro ao alterar status: " +
                                        e.getMessage()
                        );
                    }

                    break;
                }

                case 0: {
                    System.out.println("Saindo do sistema...");
                    break;
                }

                default: {
                    System.out.println("Opção inválida!");
                    break;
                }
            }

        } while (opcao != 0);

        scanner.close();
    }
}