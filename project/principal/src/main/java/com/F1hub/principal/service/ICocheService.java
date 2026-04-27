
package com.F1hub.principal.service;

import com.F1hub.principal.Dto.CrearCocheDto;
import com.F1hub.principal.Dto.CocheDto;
import com.F1hub.principal.model.Coche;
import com.F1hub.principal.model.Equipo;
import java.util.List;

/**
 *
 * @author Jordy
 */
public interface ICocheService {
    
    void CrearCoche(Coche coche, Equipo equipo);
    void ModificarCoche(Coche coche);
    List<CocheDto> ObtenerTodos();
    Coche ObtenerCoche(Long cocheId);
    void EliminarCoche(Coche coche);
    List<Coche> findAllByOrderByNombreAsc();
    List<Coche> findCochesDelEquipoDelUsuario(Integer usuarioId);
}
