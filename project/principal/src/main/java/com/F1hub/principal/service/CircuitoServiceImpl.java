/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.service;
import com.F1hub.principal.DAO.Calendario.ICalendarioDAO;
import org.springframework.beans.factory.annotation.Autowired; 
import java.util.List; 
import com.F1hub.principal.DAO.ICircuitoDAO;
import com.F1hub.principal.model.Circuito;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
/**
 *
 * @author Jorge Cáceres
 */

@Service
public class CircuitoServiceImpl implements ICircuitoService{
   @Autowired 
   ICircuitoDAO circuitoDAO;
   
   @Autowired
    ICalendarioDAO _calendarioDAO;
   
   @Override
   public List<Circuito> buscarTodos() 
   {
    return circuitoDAO.buscarTodos();
   }
   
   @Override
   public Circuito buscarCircuitoPorId(Integer idCircuito)
   {
       return circuitoDAO.buscarCircuitoPorId(idCircuito);
   }
        
   
   @Override
   public void guardarCircuito(Circuito circuito)
   {
       circuitoDAO.guardarCircuito(circuito);
   }
   
   @Override
   public void eliminarCircuito(Integer idCircuito) 
   {
       circuitoDAO.eliminarCircuito(idCircuito);
   }
   
   @Override
   public void actualizarCircuito(Circuito circuito)
   {
       circuitoDAO.actualizarCircuito(circuito);
   } 
   @Override
   public List<Circuito> buscarPorNombre(String nombre)
    {
        return circuitoDAO.buscarPorNombre(nombre);
    }
    
   @Override
   public List<Circuito> buscarPorCiudad(String ciudad)
    {
        return circuitoDAO.buscarPorCiudad(ciudad);
    }
    
   @Override
   public List<Circuito> buscarPorPais(String pais)
    {
        return circuitoDAO.buscarPorPais(pais);
    }

    @Override
    public boolean validoEliminarCircuito(Integer circuitoId) {
        return !_calendarioDAO.existeCalendarioAFuturoCircuito(circuitoId, LocalDateTime.now());
    }


    @Override
    public List<Circuito> findByActivoTrueOrderByNombreAsc() {
        return circuitoDAO.findByActivoTrueOrderByNombreAsc();
    }
    
}
