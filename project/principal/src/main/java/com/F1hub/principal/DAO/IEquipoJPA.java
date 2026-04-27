package com.F1hub.principal.DAO;

import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface IEquipoJPA extends JpaRepository<Equipo, Integer> {

    // Buscar por nombre exacto
    Equipo findByNombre(String nombre);

    // Buscar por nombre que contenga
    List<Equipo> findByNombreContainingIgnoreCase(String nombre);

    // Buscar por responsable principal
    List<Equipo> findByResponsablePrincipal(Usuario responsable);
    
    boolean existsByResponsables_IdUsuario(Integer usuarioId);
    
     @Query("""
        select distinct r.idUsuario
        from Equipo e
        join e.responsables r
        where r.idUsuario in :ids
    """)
    List<Integer> findResponsablesIdsQueYaTienenEquipo(@Param("ids") List<Integer> ids);
    Optional<Equipo> findFirstByResponsables_IdUsuario(Integer usuarioId);
    boolean existsByIdEquipoAndResponsables_IdUsuario(Integer equipoId, Integer responsableId);
}
