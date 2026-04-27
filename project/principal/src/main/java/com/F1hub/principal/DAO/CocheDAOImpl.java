/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;

import com.F1hub.principal.Dto.CocheDto;
import com.F1hub.principal.Dto.CrearCocheDto;
import com.F1hub.principal.model.Coche;
import com.F1hub.principal.model.Equipo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Jordy
 */
@Repository
public class CocheDAOImpl implements ICocheDAO{
    
    @Autowired
    private ICocheJPA _cocheJPA;

   
    @Override
    public void GuardarEntidad(Coche coche) {
        _cocheJPA.save(coche);
    }

    @Override
    public void ModificarCoche(CocheDto cocheDto) {
        Coche cocheMod = _cocheJPA.getById(cocheDto.getIdAuto());
        cocheMod.setNombre(cocheDto.getNombre());
        cocheMod.setCodigo(cocheDto.getCodigo());
        cocheMod.setErsCurvaLenta(cocheDto.getErsCurvaLenta());
        cocheMod.setErsCurvaMedia(cocheDto.getErsCurvaMedia());
        cocheMod.setErsCurvaRapida(cocheDto.getErsCurvaRapida());
        cocheMod.setConsumo(cocheDto.getConsumo());
        
        _cocheJPA.save(cocheMod);        
    }

    @Override
    public List<CocheDto> BuscarTodos() {
        return _cocheJPA.ObtenerTodos();
    }  

    @Override
    public Coche ObtenerCoche(Long cocheId) {
        Optional<Coche> optional =  _cocheJPA.findById(cocheId);
        return optional.orElse(null);
    }

    @Override
    public List<Coche> findCochesDelEquipoDelUsuario(Integer usuarioId) {
        return _cocheJPA.findCochesDelEquipoDelUsuario(usuarioId);
    }

    @Override
    public List<Coche> findAllByOrderByNombreAsc() {
        return _cocheJPA.findAllByOrderByNombreAsc();
    }

    @Override
    public void EliminarCoche(Coche coche) {
        _cocheJPA.delete(coche);
    }
    
}
