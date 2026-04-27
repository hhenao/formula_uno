package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
/**
 *
 * @author Hernan Andres Henao
 */


@Repository
public class EquipoDAOImpl implements IEquipoDAO {

    @Autowired
    IEquipoJPA equipoJPA;

    @Override
    public List<Equipo> buscarTodos() {
        return equipoJPA.findAll();
    }

    @Override
    public Equipo buscarEquipoPorId(Integer idEquipo) {
        Optional<Equipo> optional = equipoJPA.findById(idEquipo);
        return optional.orElse(null);
    }

    @Override
    public List<Equipo> buscarEquiposPorResponsable(Usuario responsable) {
        return equipoJPA.findByResponsablePrincipal(responsable);
    }

    @Override
    public List<Equipo> buscarEquiposPorNombre(String nombre) {
        return equipoJPA.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public Equipo guardar(Equipo equipo) {
        return equipoJPA.save(equipo);
    }

    @Override
    public void eliminar(Integer idEquipo) {
        equipoJPA.deleteById(idEquipo);
    }

    @Override
    public boolean existeMiembroEnAlgunEquipo(Integer responsableId) {
        return equipoJPA.existsByResponsables_IdUsuario(responsableId);
    }
    
    @Override
    public List<Integer> filtrarMiembrosEnAlgunEquipo(List<Integer> responsablesId) {
        return equipoJPA.findResponsablesIdsQueYaTienenEquipo(responsablesId);
    }

    @Override
    public Equipo BuscarEquipoPorMiembroResponsableId(Integer responsableId) {
        Optional<Equipo> optional = equipoJPA.findFirstByResponsables_IdUsuario(responsableId);
        return optional.orElse(null);
    }

    @Override
    public boolean existeMiembroEnElEquipo(Integer equipoId, Integer responsableId) {
        return equipoJPA.existsByIdEquipoAndResponsables_IdUsuario(equipoId, responsableId);
    }
    
    
}
