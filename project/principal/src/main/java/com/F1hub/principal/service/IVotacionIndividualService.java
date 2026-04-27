/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.service;

import com.F1hub.principal.Dto.CrearVotoInvitado;
import com.F1hub.principal.Dto.PilotoResultadoDto;
import com.F1hub.principal.model.VotacionIndividual;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Jordy
 */
public interface IVotacionIndividualService {

    void CrearVotacionIndividual(Integer idUsuario, Long idVotacion, Long idPiloto);

    String registrarVotoInvitado(CrearVotoInvitado dto, Long idVotacion, Long idPiloto);

    List<PilotoResultadoDto> contarVotosPorPiloto(Long votacionId);
    
    long countVotosEnRango(LocalDateTime from, LocalDateTime to);
    long countUsuariosUnicosEnRango(LocalDateTime from, LocalDateTime to);

    long countEmailsUnicosEnRango(LocalDateTime from, LocalDateTime to);

    List<Object[]> votosPorVotacionEnRango(LocalDateTime from, LocalDateTime to);

    long countVotacionesDistintasConVotos(LocalDateTime from, LocalDateTime to);

    List<Object[]> votosPorPilotoEnRango(LocalDateTime from, LocalDateTime to);

    List<Object[]> votosPorEmailEnRango(LocalDateTime from, LocalDateTime to);

    List<Object[]> ultimosVotosEnRango(LocalDateTime from, LocalDateTime to);

    void eliminarVoto(VotacionIndividual voto);
    VotacionIndividual ObtenerVotacionIndividualPorVotacionIdYUsuarioId(Long votacionId, Integer usuarioId);
    List<Object[]> rankingPilotosPorEquipo(Integer equipoId);
}
