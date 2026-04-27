/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;
import com.F1hub.principal.model.Circuito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
/**
 *
 * @author Jorge Cáceres
 */
@Repository
public interface CircuitoJPA extends JpaRepository<Circuito, Integer>{
    List<Circuito> findByNombre(String nombre); 
    List<Circuito> findByCiudad(String ciudad); 
    List<Circuito> findByPais(String pais); 
    List<Circuito> findByActivoTrueOrderByNombreAsc();
}
