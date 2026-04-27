package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Piloto;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
/**
 *
 * @author Zihao He
 */
public class PilotoDAOImpl implements IPilotoDAO {
    @Autowired
    private IPilotoJPA _pilotoJPA;


    public void GuardarEntidad(Piloto p){
        _pilotoJPA.save(p);
    }
    
    public List<Piloto> BuscarTodos() {
        return _pilotoJPA.findAll();
    }

    @Override
    public List<Piloto> ObtenerPiltosById(List<Long> ids) {
        return _pilotoJPA.findAllById(ids);
    }

    @Override
    public Piloto ObtenerPilotoById(Long id) {
        Optional<Piloto> opt = _pilotoJPA.findById(id);
        return opt.orElse(null);
    }

    @Override
    public boolean EsNumeroDorsalValido(String dorsal) {
        Piloto piloto =  _pilotoJPA.findByDorsal(dorsal);
        
        if(piloto != null){
            return false;
        }
        
        return true;
    }

    @Override
    public Piloto getPilotoByIdYEquipoId(Integer equipoId, Long pilotoId) {
        Optional<Piloto> opt = _pilotoJPA.findByIdAndEquipo_IdEquipo(pilotoId, equipoId);
        return opt.orElse(null);      
    }
}
