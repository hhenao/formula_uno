package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Usuario;
import java.util.List;

/**
 *
 * @author Hernan Andres Henao
 */

public interface IUsuarioDAO {

    List<Usuario> buscarTodos();

    Usuario buscarUsuarioPorId(Integer idUsuario);

    Usuario buscarPorUsuario(String usuario);

    Usuario buscarPorEmail(String email);

    Usuario buscarPorCredenciales(String usuario, String contrasena);

    boolean existeUsuario(String usuario);

    boolean existeEmail(String email);

    Usuario guardar(Usuario usuario);

    void eliminar(Integer idUsuario);
    List<Usuario> buscarTodosResponsables();
    List<Usuario> ObtenerUsuariosPorIds(List<Integer> ids);
    List<Usuario> listarNoAdminOrdenado();
}

