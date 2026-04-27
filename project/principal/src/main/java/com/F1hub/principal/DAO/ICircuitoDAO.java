/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;
import java.util.List;
import com.F1hub.principal.model.Circuito;
/**
 *
 * @author Jorge Cáceres
 */
public interface ICircuitoDAO {
    List<Circuito> buscarTodos(); 
    Circuito buscarCircuitoPorId(Integer idCircuito); 
    void guardarCircuito(Circuito circuito); 
    void eliminarCircuito(Integer idCircuito); 
    void actualizarCircuito(Circuito circuito);
    List<Circuito> buscarPorNombre(String nombre); 
    List<Circuito> buscarPorCiudad(String ciudad); 
    List<Circuito> buscarPorPais(String pais); 
    List<Circuito> findByActivoTrueOrderByNombreAsc();
}
