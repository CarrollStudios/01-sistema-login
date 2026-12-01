
package br.edu.principal;

import java.util.Scanner;
import java.util.ArrayList;

public class Principal {

    static ArrayList<String> usuarios = new ArrayList<>();
    static ArrayList<String> senhas = new ArrayList<>();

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

    // Verificação de campos vazios

    public static boolean campoVazio(String usuarioDigitado, String senhaDigitada) {
        return usuarioDigitado.isEmpty() ||
               senhaDigitada.isEmpty();
    }

    public static String lerTexto(Scanner sc) {
        return sc.nextLine().trim();
    }

    // Método de cadastro

    public static void cadastrar(Scanner sc) {

        System.out.println("Digite um nome de usuário:");
        String usuario = lerTexto(sc);

        System.out.println("Digite uma senha:");
        String senha = lerTexto(sc);

        if (campoVazio(usuario, senha)) {

            System.out.println("Preencha todos os campos!");

        } else if (usuarios.contains(usuario)) {

            System.out.println("Esse usuário já está cadastrado.");

        } else {

            usuarios.add(usuario);
            senhas.add(senha);

            System.out.println("Cadastro realizado com sucesso!");
        }
    }

    // Método de autenticação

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

            } //fecha if
            int posicao = usuarios.indexOf(usuarioDigitado);
            
            if (posicao == -1) {
                tentativas--;
                System.out.println("Usuário ou senha inválidos.");
                } else {
                    if (senhas.get(posicao).equals(senhaDigitada)) {
                        System.out.println("Login realizado com sucesso.");
                        return true;
                        } else {
                            tentativas--;
                            System.out.println("Usuário ou senha inválidos.");
                            }
                    }

        } //fecha o while
        System.out.println("Tentativas esgotadas de login.");
        return false;
    }
}

