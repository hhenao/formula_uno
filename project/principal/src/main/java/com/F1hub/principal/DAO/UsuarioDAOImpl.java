package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Enum.Rol;
import com.F1hub.principal.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 *
 * @author Hernan Andres Henao
 */

@Repository
public class UsuarioDAOImpl implements IUsuarioDAO {

    @Autowired
    private IUsuarioJPA usuarioJPA;

    @Override
    public List<Usuario> buscarTodos() {
        return usuarioJPA.findAll();
    }

    @Override
    public Usuario buscarUsuarioPorId(Integer idUsuario) {
        Optional<Usuario> opt = usuarioJPA.findById(idUsuario);
        return opt.orElse(null);
    }

    @Override
    public Usuario buscarPorUsuario(String usuario) {
        return usuarioJPA.findByUsuario(usuario);
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        return usuarioJPA.findByEmail(email);
    }

    @Override
    public Usuario buscarPorCredenciales(String usuario, String contrasena) {
        return usuarioJPA.findByUsuarioAndContrasena(usuario, contrasena);
    }

    @Override
    public boolean existeUsuario(String usuario) {
        return usuarioJPA.existsByUsuario(usuario);
    }

    @Override
    public boolean existeEmail(String email) {
        return usuarioJPA.existsByEmail(email);
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        return usuarioJPA.save(usuario);
    }

    @Override
    public void eliminar(Integer idUsuario) {
        usuarioJPA.deleteById(idUsuario);
    }

    @Override
    public List<Usuario> buscarTodosResponsables() {
        return usuarioJPA.findByRolAndValidadoTrue(Rol.RESPONSABLE.toString());
    }

    @Override
    public List<Usuario> ObtenerUsuariosPorIds(List<Integer> ids) {
        return usuarioJPA.findByIdUsuarioInAndRolAndValidadoTrue(ids, Rol.RESPONSABLE.toString());
    }
    
    @Override
    public List<Usuario> listarNoAdminOrdenado() {
        return usuarioJPA.findByRolNotOrderByNombreAsc("ADMIN");
    }
}
