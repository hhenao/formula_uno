/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;

import com.F1hub.principal.Dto.VotacionSimpleDto;
import com.F1hub.principal.model.Votacion;
import java.util.List;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Jordy
 */
public interface IVotacionDAO {
    void CrearVotacion(Votacion votacion);
    Votacion ObtenerVotacionPorId(Long id);
    void ActualizarVotacion(Votacion votacion);
    Votacion ObtenerVotacionPorPermalink(String permalink);
    List<VotacionSimpleDto> ObtenerTodasVotaciones();
    List<Votacion> ObtenerTodasVotacionesActivas();
    List<Votacion> findVotacionesRelacionadasPorEquipo(Integer equipoId);
}
