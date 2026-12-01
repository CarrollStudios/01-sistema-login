
package br.edu.persistencia;

import java.io.IOException;

import br.edu.modelo.Usuario;

public class TesteUsuarioDAO {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        try {

            Usuario primeiroUsuario = new Usuario("hads", "12345678");

            System.out.println("Cadastro do primeiro usuario: "
                    + dao.cadastrar(primeiroUsuario));

            System.out.println("ID do primeiro usuario: "
                    + primeiroUsuario.getId());

            Usuario segundoUsuario = new Usuario("linda", "87654321");

            System.out.println("Cadastro do segundo usuario: "
                    + dao.cadastrar(segundoUsuario));

            System.out.println("ID do segundo usuario: "
                    + segundoUsuario.getId());

            System.out.println("Cadastro duplicado: "
                    + dao.cadastrar(new Usuario("hads", "12345678")));

            System.out.println("Cadastro com nome de 12 caracteres: "
                    + dao.cadastrar(
                            new Usuario("usuario12345", "12345678")));

            System.out.println("Cadastro com nome de 13 caracteres: "
                    + dao.cadastrar(
                            new Usuario("usuario123456", "12345678")));

            Usuario usuarioAutenticado =
                    dao.autenticarUsuario("hads", "12345678");

            if (usuarioAutenticado != null) {
                System.out.println("Login correto: true");
                System.out.println("ID recuperado: "
                        + usuarioAutenticado.getId());
            } else {
                System.out.println("Login correto: false");
            }

            System.out.println("Login com nome de 12 caracteres: "
                    + dao.autenticar("usuario12345", "12345678"));

            System.out.println("Login com senha incorreta: "
                    + dao.autenticar("hads", "00000000"));

            System.out.println("Cadastro com usuario vazio: "
                    + dao.cadastrar(new Usuario("", "12345678")));

            System.out.println("Cadastro com senha vazia: "
                    + dao.cadastrar(new Usuario("teste", "")));

        } catch (IOException e) {

            System.out.println("Erro: " + e.getMessage());

        }
    }
}
