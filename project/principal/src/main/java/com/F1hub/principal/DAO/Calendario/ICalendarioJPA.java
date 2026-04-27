/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.F1hub.principal.DAO.Calendario;

import com.F1hub.principal.model.Calendario;
import com.F1hub.principal.model.Coche;
import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Jordy
 */
public interface ICalendarioJPA extends JpaRepository<Calendario, Integer>{
    boolean existsByCircuito_IdCircuitoAndFechaYHoraAfter(Integer circuitoId, LocalDateTime fecha);
}
