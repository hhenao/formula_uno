/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.service;

import com.F1hub.principal.DAO.Calendario.ICalendarioDAO;
import com.F1hub.principal.model.Calendario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Jordy
 */
@Service
public class CalendarioServiceImpl implements ICalendarioService{

    @Autowired
    private ICalendarioDAO _calendarioDAO;
    
    @Override
    public void Crear(Calendario calendario) {
        _calendarioDAO.GuardarEntidad(calendario);
    }

    @Override
    public void Actualizar(Calendario calendario) {
        _calendarioDAO.GuardarEntidad(calendario);
    }

    @Override
    public void Eliminar(Calendario calendario) {
        _calendarioDAO.Eliminar(calendario);
    }
    
    @Override
    public List<Calendario> ObtenerTodos(){
        return _calendarioDAO.ObtenerTodos();
    }
    
    @Override
    public Calendario ObtenerPorId(Integer id){
        return _calendarioDAO.BuscarPorId(id);
    }
    
    
}
