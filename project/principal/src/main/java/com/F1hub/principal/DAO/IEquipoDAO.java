package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Usuario;

import java.util.List;
import java.util.Optional;
/**
 *
 * @author Hernan Andres Henao
 */
public interface IEquipoDAO {

    List<Equipo> buscarTodos();

    Equipo buscarEquipoPorId(Integer idEquipo);

    List<Equipo> buscarEquiposPorResponsable(Usuario responsable);

    List<Equipo> buscarEquiposPorNombre(String nombre);

    Equipo guardar(Equipo equipo);

    void eliminar(Integer idEquipo);
    
    boolean existeMiembroEnAlgunEquipo(Integer responsableId);
     List<Integer> filtrarMiembrosEnAlgunEquipo(List<Integer> responsablesId);
     
    Equipo BuscarEquipoPorMiembroResponsableId(Integer responsableId); 
    boolean existeMiembroEnElEquipo(Integer equipoId, Integer responsableId);
}
