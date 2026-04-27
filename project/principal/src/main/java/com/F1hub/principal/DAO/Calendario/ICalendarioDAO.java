/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO.Calendario;

import com.F1hub.principal.model.Calendario;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author Jordy
 */
public interface ICalendarioDAO {
    void GuardarEntidad(Calendario calendario);
    Calendario BuscarPorId(Integer id);
    List<Calendario> ObtenerTodos();
    void Eliminar(Calendario calendario);
    boolean existeCalendarioAFuturoCircuito(Integer circuitoId, LocalDateTime fecha);
}
