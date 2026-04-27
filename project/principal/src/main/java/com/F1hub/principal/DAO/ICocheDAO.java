/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;

import com.F1hub.principal.Dto.CrearCocheDto;
import com.F1hub.principal.Dto.CocheDto;
import com.F1hub.principal.model.Coche;
import java.util.List;

/**
 *
 * @author Jordy
 */

public interface ICocheDAO {
    void GuardarEntidad(Coche coche);
    void ModificarCoche(CocheDto modificarCocheDto);
    List<CocheDto> BuscarTodos();
    Coche ObtenerCoche(Long cocheId);
    List<Coche> findCochesDelEquipoDelUsuario(Integer usuarioId);

    List<Coche> findAllByOrderByNombreAsc();
    void EliminarCoche(Coche coche);
}
