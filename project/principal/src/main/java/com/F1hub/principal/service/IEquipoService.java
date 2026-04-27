package com.F1hub.principal.service;

import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface IEquipoService {
    List<Equipo> buscarTodos();
    Equipo buscarEquipoPorId(Integer idEquipo);
    List<Equipo> buscarEquiposPorResponsable(Usuario responsable);
    List<Equipo> buscarEquiposPorNombre(String nombre);
    Equipo guardar(Equipo equipo);
    void eliminar(Integer idEquipo);
    boolean existeMiembroEnAlgunEquipo(Integer responsableId);
    Equipo BuscarEquipoPorMiembroResponsableId(Integer responsableId); 
    boolean existeMiembroEnElEquipo(Integer equipoId, Integer responsableId);
}
