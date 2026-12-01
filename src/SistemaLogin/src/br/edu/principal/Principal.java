package br.edu.app;

import java.util.Scanner;
import java.util.ArrayList;
import br.edu.modelo.Usuario;

public class Main {

    static int proximoId = 1;

    static ArrayList<Usuario> usuarios = new ArrayList<>();

    public static void main(String[] args) {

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
    }

    public static boolean campoVazio(String usuarioDigitado, String senhaDigitada) {
        return usuarioDigitado.isEmpty() ||
               senhaDigitada.isEmpty();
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

        } else if (usuarioExiste(usuario)) {

            System.out.println("Esse usuário já está cadastrado.");

        } else {

            Usuario novoUsuario = new Usuario(usuario, senha);

            novoUsuario.setId(proximoId);
            proximoId++;

            usuarios.add(novoUsuario);

            System.out.println("Cadastro realizado com sucesso!");
            System.out.println("ID do usuário: " + novoUsuario.getId());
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

            Usuario usuarioEncontrado = null;

            for (Usuario u : usuarios) {

                if (u.getUsuario().equals(usuarioDigitado)) {

                    usuarioEncontrado = u;
                    break;
                }
            }

            if (usuarioEncontrado == null) {

                tentativas--;
                System.out.println("Usuário ou senha inválidos.");

            } else {

                if (usuarioEncontrado.getSenha().equals(senhaDigitada)) {

                    System.out.println("Login realizado com sucesso.");
                    System.out.println("Seu ID é: " + usuarioEncontrado.getId());

                    return true;

                } else {

                    tentativas--;
                    System.out.println("Usuário ou senha inválidos.");
                }
            }
        }

        System.out.println("Tentativas esgotadas de login.");
        return false;
    }

    public static boolean usuarioExiste(String nome) {

        for (Usuario u : usuarios) {

            if (u.getUsuario().equals(nome)) {
                return true;
            }
        }

        return false;
    }
}
