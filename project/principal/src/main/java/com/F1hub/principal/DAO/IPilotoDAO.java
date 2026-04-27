package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Piloto;
import java.util.List;

/**
 *
 * @author Zihao He
 */
public interface IPilotoDAO {
    void GuardarEntidad(Piloto p);
    List<Piloto> BuscarTodos();
    List<Piloto> ObtenerPiltosById(List<Long> id);
    Piloto ObtenerPilotoById(Long id);
    boolean EsNumeroDorsalValido(String dorsal);
    
    Piloto getPilotoByIdYEquipoId(Integer equipoId,Long pilotoId);
    
}
