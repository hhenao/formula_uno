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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Jordy
 */

@Repository
public class VotacionIndividualDAOImpl implements IVotacionIndividualDAO{

    @Autowired
    private IVotacionIndividualJPA _votacionIndividualJPA;
    
    @Override
    public VotacionIndividual CrearVotacionIndividual(VotacionIndividual votacionIndividual) {
        return _votacionIndividualJPA.save(votacionIndividual);
    }

    @Override
    public List<PilotoResultadoDto> contarVotosPorPiloto(Long votacionId) {
        return _votacionIndividualJPA.contarVotosPorPiloto(votacionId);
    }

    @Override
    public long countVotosEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualJPA.countVotosEnRango(from, to);
    }

    @Override
    public long countUsuariosUnicosEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualJPA.countUsuariosUnicosEnRango(from, to);
    }

    @Override
    public long countEmailsUnicosEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualJPA.countEmailsUnicosEnRango(from, to);
    }

    @Override
    public List<Object[]> votosPorVotacionEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualJPA.votosPorVotacionEnRango(from, to);
    }

    @Override
    public long countVotacionesDistintasConVotos(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualJPA.countVotacionesDistintasConVotos(from, to);
    }

    @Override
    public List<Object[]> votosPorPilotoEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualJPA.votosPorPilotoEnRango(from, to);
    }

    @Override
    public List<Object[]> votosPorEmailEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualJPA.votosPorEmailEnRango(from, to);
    }

    @Override
    public List<Object[]> ultimosVotosEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualJPA.ultimosVotosEnRango(from, to);
    }

    @Override
    public void eliminarVoto(VotacionIndividual voto) {
        _votacionIndividualJPA.delete(voto);
    }

    @Override
    public VotacionIndividual ObtenerVotacionIndividualPorId(Long votacionIndivId){
        Optional<VotacionIndividual> optional = _votacionIndividualJPA.findById(votacionIndivId);
        return optional.orElse(null);        
    }
    
    @Override
    public VotacionIndividual ObtenerVotacionIndividualPorVotacionIdYUsuarioId(Long votacionId, Integer usuarioId){
        Optional<VotacionIndividual> optional = _votacionIndividualJPA.buscarPorVotacionYUsuario(votacionId, usuarioId);
        return optional.orElse(null);      
    }

    @Override
    public List<Object[]> rankingPilotosPorEquipo(Integer equipoId) {
        return _votacionIndividualJPA.rankingPilotosPorEquipo(equipoId);
    }
    
    
    
    
    
}
