/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;

import com.F1hub.principal.Dto.PilotoResultadoDto;
import com.F1hub.principal.model.Votacion;
import com.F1hub.principal.model.VotacionIndividual;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Jordy
 */
public interface IVotacionIndividualJPA extends JpaRepository<VotacionIndividual, Long>{
       @Query("""
        select new com.F1hub.principal.Dto.PilotoResultadoDto(
            p.id,
            p.nombre,
            count(vi.idVotacionIndividual)
        )
        from Votacion v
        join v.pilotosVotacion p
        left join v.votos vi
            on vi.pilotoVotado = p
        where v.idVotacion = :vId
        group by p.id, p.nombre
        order by count(vi.idVotacionIndividual) desc, p.nombre asc
    """)
    List<PilotoResultadoDto> contarVotosPorPiloto(@Param("vId") Long votacionId);
    
        // KPI 1: total votos en el rango
    @Query("""
        SELECT COUNT(vi)
        FROM VotacionIndividual vi
        WHERE vi.fechaVoto BETWEEN :from AND :to
    """)
    long countVotosEnRango(@Param("from") LocalDateTime from,
                           @Param("to") LocalDateTime to);

    // KPI 2: votantes únicos por usuario (solo los que tienen usuario)
    @Query("""
        SELECT COUNT(DISTINCT vi.usuario.id)
        FROM VotacionIndividual vi
        WHERE vi.usuario IS NOT NULL
          AND vi.fechaVoto BETWEEN :from AND :to
    """)
    long countUsuariosUnicosEnRango(@Param("from") LocalDateTime from,
                                   @Param("to") LocalDateTime to);

    // KPI 3: votantes únicos por email (incluye anónimos y usuarios)
    @Query("""
        SELECT COUNT(DISTINCT vi.email)
        FROM VotacionIndividual vi
        WHERE vi.email IS NOT NULL
          AND vi.fechaVoto BETWEEN :from AND :to
    """)
    long countEmailsUnicosEnRango(@Param("from") LocalDateTime from,
                                 @Param("to") LocalDateTime to);

    // Tabla 1: participación por votación (qué votación se usa más)
    // row[0]=Votacion, row[1]=Long count
    @Query("""
        SELECT vi.votacion, COUNT(vi)
        FROM VotacionIndividual vi
        WHERE vi.fechaVoto BETWEEN :from AND :to
        GROUP BY vi.votacion
        ORDER BY COUNT(vi) DESC
    """)
    List<Object[]> votosPorVotacionEnRango(@Param("from") LocalDateTime from,
                                          @Param("to") LocalDateTime to);

    // KPI adicional: cuántas votaciones distintas recibieron votos
    @Query("""
        SELECT COUNT(DISTINCT vi.votacion.idVotacion)
        FROM VotacionIndividual vi
        WHERE vi.fechaVoto BETWEEN :from AND :to
    """)
    long countVotacionesDistintasConVotos(@Param("from") LocalDateTime from,
                                         @Param("to") LocalDateTime to);

    // Tabla 2: top pilotos votados
    // row[0]=Piloto, row[1]=Long count
    @Query("""
        SELECT vi.pilotoVotado, COUNT(vi)
        FROM VotacionIndividual vi
        WHERE vi.fechaVoto BETWEEN :from AND :to
        GROUP BY vi.pilotoVotado
        ORDER BY COUNT(vi) DESC
    """)
    List<Object[]> votosPorPilotoEnRango(@Param("from") LocalDateTime from,
                                        @Param("to") LocalDateTime to);

    // (Opcional) Tabla 3: top votantes por email (para ver usuarios que más votan)
    // row[0]=String email, row[1]=Long count
    @Query("""
        SELECT vi.email, COUNT(vi)
        FROM VotacionIndividual vi
        WHERE vi.email IS NOT NULL
          AND vi.fechaVoto BETWEEN :from AND :to
        GROUP BY vi.email
        ORDER BY COUNT(vi) DESC
    """)
    List<Object[]> votosPorEmailEnRango(@Param("from") LocalDateTime from,
                                       @Param("to") LocalDateTime to);

    // (Opcional) Detalle listado: últimos votos en rango (para auditoría visual)
    // row[0]=fechaVoto, row[1]=Votacion, row[2]=Piloto, row[3]=email
    @Query("""
        SELECT vi.fechaVoto, vi.votacion, vi.pilotoVotado, vi.email
        FROM VotacionIndividual vi
        WHERE vi.fechaVoto BETWEEN :from AND :to
        ORDER BY vi.fechaVoto DESC
    """)
    List<Object[]> ultimosVotosEnRango(@Param("from") LocalDateTime from,
                                      @Param("to") LocalDateTime to);
    
    @Query("""
        select vi
        from VotacionIndividual vi
        where vi.votacion.idVotacion = :votacionId
          and vi.usuario.idUsuario = :usuarioId
    """)
    Optional<VotacionIndividual> buscarPorVotacionYUsuario(@Param("votacionId") Long votacionId,
                                                          @Param("usuarioId") Integer usuarioId);

    @Query("""
        select p, count(vi.idVotacionIndividual) as totalVotos
        from VotacionIndividual vi
        join vi.pilotoVotado p
        where p.equipo.idEquipo = :equipoId
        group by p
        order by totalVotos desc
    """)
    List<Object[]> rankingPilotosPorEquipo(@Param("equipoId") Integer equipoId);


}
