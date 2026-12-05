package br.edu.servico;
import java.io.IOException;
import br.edu.modelo.Usuario;
import br.edu.persistencia.UsuarioDAO;

public class UsuarioService {
    
    private UsuarioDAO dao;

    public UsuarioService() {
        this.dao = new UsuarioDAO();
    }
    public boolean cadastrar(Usuario usuario) throws IOException {

    return dao.cadastrar(usuario);
    }
    
    public Usuario autenticar(String nome, String senha)
        throws IOException {

    return dao.autenticarUsuario(nome, senha);

}

}
