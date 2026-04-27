package com.F1hub.principal.service;

import com.F1hub.principal.DAO.IEquipoDAO;
import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipoServiceImpl implements IEquipoService {

    @Autowired
    private IEquipoDAO equipoDAO;

    @Override
    public List<Equipo> buscarTodos() {
        return equipoDAO.buscarTodos();
    }

    @Override
    public Equipo buscarEquipoPorId(Integer idEquipo) {
        return equipoDAO.buscarEquipoPorId(idEquipo);
    }

    @Override
    public List<Equipo> buscarEquiposPorResponsable(Usuario responsable) {
        return equipoDAO.buscarEquiposPorResponsable(responsable);
    }

    @Override
    public List<Equipo> buscarEquiposPorNombre(String nombre) {
        return equipoDAO.buscarEquiposPorNombre(nombre);
    }

    @Override
    public Equipo guardar(Equipo equipo) {
        return equipoDAO.guardar(equipo);
    }

    @Override
    public void eliminar(Integer idEquipo) {
        equipoDAO.eliminar(idEquipo);
    }

    @Override
    public boolean existeMiembroEnAlgunEquipo(Integer responsableId) {
        return equipoDAO.existeMiembroEnAlgunEquipo(responsableId);
    }

    @Override
    public Equipo BuscarEquipoPorMiembroResponsableId(Integer responsableId) {
        return equipoDAO.BuscarEquipoPorMiembroResponsableId(responsableId);
    }

    @Override
    public boolean existeMiembroEnElEquipo(Integer equipoId, Integer responsableId) {
        return equipoDAO.existeMiembroEnElEquipo(equipoId, responsableId);
    }
}
