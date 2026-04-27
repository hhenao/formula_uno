/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.service;

import com.F1hub.principal.Dto.CrearVotacionDto;
import com.F1hub.principal.Dto.VotacionDto;
import com.F1hub.principal.Dto.VotacionSimpleDto;
import com.F1hub.principal.model.Votacion;
import java.util.List;

/**
 *
 * @author Jordy
 */
public interface IVotacionService {
    void CrearVotacion(CrearVotacionDto dto) throws Exception;

    void ModificarVotacion(VotacionSimpleDto dto);
    void DeshabilitarVotacion(Long idVotacion);
    
    Votacion ObtenerVotacionPorPermalink(String permalink);
    
    List<VotacionSimpleDto> ObtenerTodasVotaciones();
    List<Votacion> ObtenerTodasVotacionesActivas();
    
    Votacion ObtenerVotacionPorId(Long id);
    List<Votacion> findVotacionesRelacionadasPorEquipo(Integer equipoId);
}
