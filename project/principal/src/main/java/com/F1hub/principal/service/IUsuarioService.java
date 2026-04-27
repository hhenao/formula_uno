package com.F1hub.principal.service;

import com.F1hub.principal.model.Usuario;
import java.util.List;

public interface IUsuarioService {

    List<Usuario> buscarTodos();

    Usuario buscarUsuarioPorId(Integer idUsuario);

    List<Usuario> buscarTodosResponsables();
    List<Usuario> obtenerUsuariosResponsablesPorIds(List<Integer> ids);
    List<Usuario> listarUsuariosAdmin();

    Usuario buscarPorUsuario(String usuario);

    Usuario buscarPorEmail(String email);

    Usuario login(String usuario, String contrasena) throws Exception;

    Usuario registrar(Usuario usuario) throws Exception;

    Usuario guardar(Usuario usuario);

    void validar(Integer idUsuario);

    void eliminar(Integer idUsuario);
    List<Usuario> buscarTodosResponsablesSinEquipo();
}
