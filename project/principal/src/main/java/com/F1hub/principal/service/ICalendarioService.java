/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.F1hub.principal.service;

import com.F1hub.principal.model.Calendario;
import java.util.List;

/**
 *
 * @author Jordy
 */
public interface ICalendarioService {
    void Crear(Calendario calendario);
    void Actualizar(Calendario calendario);
    void Eliminar(Calendario calendario);
    List<Calendario> ObtenerTodos();
    Calendario ObtenerPorId(Integer id);
}
