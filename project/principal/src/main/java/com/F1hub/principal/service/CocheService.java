
package com.F1hub.principal.service;

import com.F1hub.principal.DAO.ICocheDAO;
import com.F1hub.principal.Dto.CocheDto;
import com.F1hub.principal.Dto.CrearCocheDto;
import com.F1hub.principal.model.Coche;
import com.F1hub.principal.model.Equipo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



/**
 *
 * @author Jordy
 */

@Service
public class CocheService implements ICocheService {
        
    @Autowired
    private ICocheDAO _cocheDAO;
    

    public void ModificarCoche(Coche coche){
        _cocheDAO.GuardarEntidad(coche);  
    }
    
    public List<CocheDto> ObtenerTodos(){
        return _cocheDAO.BuscarTodos();  
    }

    @Override
    public void CrearCoche(Coche coche, Equipo equipo) {
        coche.setEquipo(equipo);
        _cocheDAO.GuardarEntidad(coche);
    }
    
    @Override
    public Coche ObtenerCoche(Long cocheId){
        return _cocheDAO.ObtenerCoche(cocheId);
    }

    @Override
    public List<Coche> findCochesDelEquipoDelUsuario(Integer usuarioId) {
        return _cocheDAO.findCochesDelEquipoDelUsuario(usuarioId);
    }
    @Override
    public List<Coche> findAllByOrderByNombreAsc() {
        return _cocheDAO.findAllByOrderByNombreAsc();
    }

    @Override
    public void EliminarCoche(Coche coche) {
        _cocheDAO.EliminarCoche(coche);
    }
    
    
}
