
package com.F1hub.principal.DAO;

import com.F1hub.principal.Dto.CocheDto;
import com.F1hub.principal.model.Coche;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface ICocheJPA extends JpaRepository<Coche, Long>{

    @Query("""
           SELECT new com.F1hub.principal.Dto.CocheDto(c.id, c.nombre, c.codigo, c.ersCurvaLenta, c.ersCurvaMedia, c.ersCurvaRapida, c.consumo)
           FROM Coche c
           """)
    List<CocheDto> ObtenerTodos();

    
    @Query("""
        SELECT DISTINCT c
        FROM Coche c
        JOIN c.equipo e
        JOIN e.responsables u
        WHERE u.id = :usuarioId
        ORDER BY c.nombre
    """)
    List<Coche> findCochesDelEquipoDelUsuario(@Param("usuarioId") Integer usuarioId);

    List<Coche> findAllByOrderByNombreAsc();
}
