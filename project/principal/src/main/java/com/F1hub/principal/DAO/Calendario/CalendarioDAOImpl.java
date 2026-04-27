/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO.Calendario;

import com.F1hub.principal.model.Calendario;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Jordy
 */
@Repository
public class CalendarioDAOImpl implements ICalendarioDAO{
    
    @Autowired
    private ICalendarioJPA _calendarioJPA;

    @Override
    public void GuardarEntidad(Calendario calendario) {
        _calendarioJPA.save(calendario);
    }

    @Override
    public Calendario BuscarPorId(Integer id) {
        Optional<Calendario> optional = _calendarioJPA.findById(id);
        if (optional.isPresent()) 
        { 
            return optional.get(); 
        } 
        return null;      
    }

    @Override
    public List<Calendario> ObtenerTodos() {
        return _calendarioJPA.findAll();
    }
    
    @Override
    public void Eliminar(Calendario calendario){
        _calendarioJPA.delete(calendario);
    }
    
    @Override
    public boolean existeCalendarioAFuturoCircuito(Integer circuitoId, LocalDateTime fecha){
        return _calendarioJPA.existsByCircuito_IdCircuitoAndFechaYHoraAfter(circuitoId, fecha);
    } 
    
    
}
