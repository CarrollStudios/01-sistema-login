package br.edu.app;

import java.util.Scanner;
import java.io.IOException;
import br.edu.modelo.Usuario;
import br.edu.servico.UsuarioService;

public class Main {

    static UsuarioService service;

    public static void main(String[] args) {
        
        try {
            
            service = new UsuarioService();
            
            } catch (RuntimeException e) {
     
                System.out.println("Não foi possível inicializar o sistema.");
        System.out.println("Verifique o arquivo de usuários.");
        
        return;
                }

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            System.out.println("===== LOGIN =====");
            System.out.println("1 - Entrar");
            System.out.println("2 - Cadastrar");
            System.out.println("0 - Sair");
            System.out.println("=================");

            System.out.println("Escolha uma opção:");
            String opcao = lerTexto(sc);

            switch (opcao) {

                case "1":
                    autenticar(sc);
                    break;

                case "2":
                    cadastrar(sc);
                    break;

                case "0":
                    System.out.println("Saindo do sistema...");
                    continuar = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
        
        sc.close();
    }

    public static boolean campoVazio(String usuarioDigitado, String senhaDigitada) {

        return usuarioDigitado.isEmpty() ||
               senhaDigitada.isEmpty();
    }

    public static boolean usuarioValido(String usuario) {

        return usuario.length() >= 4 &&
               usuario.length() <= 12 &&
               !usuario.contains(";") &&
               !usuario.contains("\n") &&
               !usuario.contains("\r");
    }

    public static boolean senhaValida(String senha) {

        return senha.length() == 8 &&
               !senha.contains(";") &&
               !senha.contains("\n") &&
               !senha.contains("\r");
    }

    public static String lerTexto(Scanner sc) {

        return sc.nextLine().trim();
    }

    public static void cadastrar(Scanner sc) {

        System.out.println("Digite um nome de usuário:");
        String usuario = lerTexto(sc);

        System.out.println("Digite uma senha:");
        String senha = lerTexto(sc);

        if (campoVazio(usuario, senha)) {

            System.out.println("Preencha todos os campos!");

        } else if (!usuarioValido(usuario)) {

            System.out.println("O usuário deve ter entre 4 e 12 caracteres.");

        } else if (!senhaValida(senha)) {

            System.out.println("A senha deve ter exatamente 8 caracteres.");

        } else {

            Usuario novoUsuario = new Usuario(usuario, senha);

            try {

                if (service.cadastrar(novoUsuario)) {

                    System.out.println("Cadastro realizado com sucesso!");
                    System.out.println("ID do usuário: " + novoUsuario.getId());

                } else {

                    System.out.println("Esse usuário já está cadastrado.");
                }

            } catch (IOException e) {

                System.out.println("Erro ao cadastrar usuário.");
                e.printStackTrace();
            }
        }
    }

    public static boolean autenticar(Scanner sc) {

        int tentativas = 3;

        while (tentativas > 0) {

            System.out.println("Digite seu usuário:");
            String usuarioDigitado = lerTexto(sc);

            System.out.println("Digite sua senha:");
            String senhaDigitada = lerTexto(sc);

            if (campoVazio(usuarioDigitado, senhaDigitada)) {

                System.out.println("Preencha todos os campos!");
                continue;
            }

            /*
             * Inicializa a variável como null porque ainda não sabemos
             * se o usuário informado existe no arquivo.
             */
            Usuario usuarioEncontrado = null;

            try {

                /*
                 * Chama o método autenticarUsuario() da classe UsuarioDAO.
                 * Envia o usuário e a senha digitados.
                 *
                 * O DAO consulta o arquivo usuarios.txt e verifica
                 * se as informações correspondem a uma conta cadastrada.
                 *
                 * Se a autenticação for válida, retorna um objeto Usuario.
                 * Caso contrário, retorna null.
                 */
                usuarioEncontrado = service.autenticar(
                    usuarioDigitado,
                    senhaDigitada
                );

            } catch (IOException e) {

                // Informa que ocorreu um erro durante a consulta ao arquivo.
                System.out.println("Erro ao consultar os usuários.");

                // Encerra o método indicando que a autenticação não foi concluída.
                return false;
            }

            /*
              Verifica o resultado da autenticação realizada pelo DAO.
             */
            if (usuarioEncontrado == null) {

                // Desconta uma tentativa quando os dados são inválidos.
                tentativas--;

                System.out.println("Usuário ou senha inválidos.");

            } else {

                // O DAO confirmou que o usuário e a senha são válidos.
                System.out.println("Login realizado com sucesso.");

                // Exibe o ID da conta autenticada.
                System.out.println("Seu ID é: " + usuarioEncontrado.getId());

                // Retorna true indicando que o login foi realizado.
                return true;
            }
        }

        System.out.println("Tentativas esgotadas de login.");
        return false;
    }
    

}
