package br.edu.app;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import br.edu.servico.UsuarioService;
import br.edu.telas.TelaLogin;

public class Main {

    private static UsuarioService service;

    public static UsuarioService getService() {
        return service;
    }

    public static void main(String[] args) {

        try {
            service = new UsuarioService();

        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(
                null,
                "Não foi possível inicializar o sistema.\n"
                + "Verifique o arquivo de usuários."
            );
            return;
        }

        SwingUtilities.invokeLater(() -> {
            TelaLogin tela = new TelaLogin();
            tela.setVisible(true);
        });
    }
}
