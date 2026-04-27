package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Hernan Andres Henao
 */

@Repository
public interface IUsuarioJPA extends JpaRepository<Usuario, Integer> {

    Usuario findByUsuario(String usuario);

    Usuario findByEmail(String email);

    Usuario findByUsuarioAndContrasena(String usuario, String contrasena);

    boolean existsByUsuario(String usuario);

    boolean existsByEmail(String email);

    List<Usuario> findByRolAndValidadoTrue(String rol);
     // Excluye ADMIN y ordena por nombre
    List<Usuario> findByRolNotOrderByNombreAsc(String rol);
    List<Usuario> findByIdUsuarioInAndRolAndValidadoTrue(List<Integer> ids, String rol);
    
}

