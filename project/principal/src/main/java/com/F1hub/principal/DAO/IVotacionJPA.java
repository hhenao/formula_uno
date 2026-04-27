/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;

import com.F1hub.principal.Dto.PilotoResultadoDto;
import com.F1hub.principal.Dto.VotacionSimpleDto;
import com.F1hub.principal.model.Votacion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Jordy
 */
public interface IVotacionJPA extends JpaRepository<Votacion, Long>{
    
    @Query("""
           select v from Votacion v where v.permalink = :permalink 
    """)
    Votacion ObtenerVotacionPorPermalink(String permalink);
    
    @Query("""
           select new com.F1hub.principal.Dto.VotacionSimpleDto(v.idVotacion, v.titulo, v.descripcion, v.activa, v.limite) 
           from Votacion v
           where v.activa
    """)
    List<VotacionSimpleDto> ObtenerTodasVotaciones();
    
    @Query("""
           select v
           from Votacion v
           where v.activa
    """)
    List<Votacion> ObtenerTodasVotacionesActivas();
    
    
     @Query("""
        select distinct v
        from Votacion v
        join v.pilotosVotacion p
        where p.equipo.idEquipo = :equipoId
        order by v.limite desc
    """)
    List<Votacion> findVotacionesRelacionadasPorEquipo(@Param("equipoId") Integer equipoId);
    
}
