package com.F1hub.principal.service;

import com.F1hub.principal.DAO.IEquipoDAO;
import com.F1hub.principal.DAO.IUsuarioDAO;
import com.F1hub.principal.model.Usuario;
import java.util.Collections;
import java.util.HashSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 *
 * @author Hernan Andres Henao
 */

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private IUsuarioDAO usuarioDAO;
    
    @Autowired
    private IEquipoDAO _equipoDAO;

    @Override
    public List<Usuario> buscarTodos() {
        return usuarioDAO.buscarTodos();
    }
    
    @Override
    public List<Usuario> buscarTodosResponsables(){
        return usuarioDAO.buscarTodosResponsables();
    }
    
    @Override
    public List<Usuario> buscarTodosResponsablesSinEquipo(){        
        List<Usuario> responsablesTotales = usuarioDAO.buscarTodosResponsables();
        if (responsablesTotales == null || responsablesTotales.isEmpty()) {
            return Collections.emptyList();
        }

        List<Integer> responsablesId = responsablesTotales.stream()
                .map(Usuario::getIdUsuario) 
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());

        if (responsablesId.isEmpty()) {
            return Collections.emptyList();
        }

        List<Integer> conEquipo = _equipoDAO.filtrarMiembrosEnAlgunEquipo(responsablesId);

        Set<Integer> conEquipoSet = (conEquipo == null)
                ? Collections.emptySet()
                : new HashSet<>(conEquipo);

        Set<Integer> vistos = new HashSet<>();

        return responsablesTotales.stream()
                .filter(u -> u != null && u.getIdUsuario() != null)
                .filter(u -> !conEquipoSet.contains(u.getIdUsuario()))
                .filter(u -> vistos.add(u.getIdUsuario())) 
                .collect(Collectors.toList());

    }
    
    
    @Override
    public List<Usuario> obtenerUsuariosResponsablesPorIds(List<Integer> ids){
        return usuarioDAO.ObtenerUsuariosPorIds(ids);
    }
    

    @Override
    public Usuario buscarUsuarioPorId(Integer idUsuario) {
        return usuarioDAO.buscarUsuarioPorId(idUsuario);
    }

    @Override
    public Usuario buscarPorUsuario(String usuario) {
        return usuarioDAO.buscarPorUsuario(usuario);
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        return usuarioDAO.buscarPorEmail(email);
    }

    @Override
    public Usuario login(String usuario, String contrasena) throws Exception {
        Usuario u = usuarioDAO.buscarPorCredenciales(usuario, contrasena);

        if (u == null)
            throw new Exception("Credenciales incorrectas.");

        if (!u.getValidado())
            throw new Exception("El usuario no está validado.");

        return u;
    }

    @Override
    public Usuario registrar(Usuario usuario) throws Exception {

        if (usuarioDAO.existeUsuario(usuario.getUsuario()))
            throw new Exception("El nombre de usuario ya existe.");

        if (usuarioDAO.existeEmail(usuario.getEmail()))
            throw new Exception("El correo ya está registrado.");

        usuario.setValidado(false);
        return usuarioDAO.guardar(usuario);
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        return usuarioDAO.guardar(usuario);
    }

    @Override
    public void validar(Integer idUsuario) {
        Usuario u = usuarioDAO.buscarUsuarioPorId(idUsuario);
        u.setValidado(true);
        usuarioDAO.guardar(u);
    }

    @Override
    public void eliminar(Integer idUsuario) {
        usuarioDAO.eliminar(idUsuario);
    }
    
    @Override
    public List<Usuario> listarUsuariosAdmin() {
        return usuarioDAO.listarNoAdminOrdenado();
    }
}
