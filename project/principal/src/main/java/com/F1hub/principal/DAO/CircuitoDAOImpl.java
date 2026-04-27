/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Repository;
import java.util.List; 
import java.util.Optional;
import com.F1hub.principal.model.Circuito;
/**
 *
 * @author Jorge Cáceres
 */
@Repository
public class CircuitoDAOImpl implements ICircuitoDAO{
    @Autowired 
    CircuitoJPA circuitoJPA;
    
    @Override 
    public List<Circuito> buscarTodos() 
    { 
        return circuitoJPA.findAll(); 
    }
    
    @Override
    public Circuito buscarCircuitoPorId(Integer idCircuito)
    {
        Optional<Circuito> optional = circuitoJPA.findById(idCircuito); 
        if (optional.isPresent()) 
        { 
            return optional.get(); 
        } return null; 
    }
            
            
    @Override        
    public void guardarCircuito(Circuito circuito)
    {
        circuitoJPA.save(circuito);
    }
    
    @Override
    public void eliminarCircuito(Integer idCircuito)
    {
        circuitoJPA.deleteById(idCircuito);
    }
    
    @Override
    public void actualizarCircuito(Circuito circuito)
    {
        circuitoJPA.save(circuito);
    }
    
    
    @Override
    public List<Circuito> buscarPorNombre(String nombre)
    {
        return circuitoJPA.findByNombre(nombre);
    }
    
    @Override
    public List<Circuito> buscarPorCiudad(String ciudad)
    {
        return circuitoJPA.findByCiudad(ciudad);
    }
    
    @Override
    public List<Circuito> buscarPorPais(String pais)
    {
        return circuitoJPA.findByPais(pais);
    }

    @Override
    public List<Circuito> findByActivoTrueOrderByNombreAsc() {
        return circuitoJPA.findByActivoTrueOrderByNombreAsc();
    }
}
