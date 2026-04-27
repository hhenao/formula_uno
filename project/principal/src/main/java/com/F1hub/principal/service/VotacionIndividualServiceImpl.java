/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.service;

import com.F1hub.principal.DAO.IPilotoDAO;
import com.F1hub.principal.DAO.IVotacionDAO;
import com.F1hub.principal.DAO.IVotacionIndividualDAO;
import com.F1hub.principal.Dto.CrearVotoInvitado;
import com.F1hub.principal.Dto.PilotoResultadoDto;
import com.F1hub.principal.DAO.IUsuarioDAO;
import com.F1hub.principal.model.Piloto;
import com.F1hub.principal.model.Usuario;
import com.F1hub.principal.model.Votacion;
import com.F1hub.principal.model.VotacionIndividual;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

/**
 *
 * @author Jordy
 */
@Service
public class VotacionIndividualServiceImpl implements IVotacionIndividualService{

    @Autowired
    private IVotacionIndividualDAO _votacionIndividualDAO;
    @Autowired
    private IVotacionDAO _votacionDAO;
    @Autowired
    private IPilotoDAO _pilotoDAO;
    @Autowired
    private IUsuarioDAO _usuarioDAO;
    
    @Override
    public void CrearVotacionIndividual(Integer idUsuario, Long idVotacion, Long idPiloto) {
        
        Votacion votacion = _votacionDAO.ObtenerVotacionPorId(idVotacion);
        if(votacion == null) throw new RuntimeException("Votación no existe");
        
        Piloto pilotoVotacion = _pilotoDAO.ObtenerPilotoById(idPiloto);        
        if(pilotoVotacion == null) throw new RuntimeException("Piloto no existe");
        
        Usuario usuarioVotacion = _usuarioDAO.buscarUsuarioPorId(idUsuario);
        if(usuarioVotacion == null) throw new RuntimeException("Usuario no existe");
        
        if (votacion.getPilotosVotacion() == null ||
        votacion.getPilotosVotacion().stream().noneMatch(p -> p.getId().equals(idPiloto))) {
            throw new RuntimeException("Ese piloto no pertenece a esta votación");
        }   
        
        if (votacion.getLimite() != null && LocalDateTime.now().isAfter(votacion.getLimite())) {
            throw new RuntimeException("La votación ya cerró.");
        }
        
        VotacionIndividual nuevaVotacionIndividual = new VotacionIndividual();
        nuevaVotacionIndividual.setEmail(usuarioVotacion.getEmail());
        nuevaVotacionIndividual.setNombrePublico(usuarioVotacion.getNombre());
        nuevaVotacionIndividual.setPilotoVotado(pilotoVotacion);
        nuevaVotacionIndividual.setUsuario(usuarioVotacion);
        nuevaVotacionIndividual.setVotacion(votacion);        

        _votacionIndividualDAO.CrearVotacionIndividual(nuevaVotacionIndividual);           
        
    }
    
    @Override
    @Transactional
    public String registrarVotoInvitado(CrearVotoInvitado dto, Long idVotacion, Long idPiloto) {

        Votacion votacion = _votacionDAO.ObtenerVotacionPorId(idVotacion);
        Piloto piloto =  _pilotoDAO.ObtenerPilotoById(idPiloto);   

        String emailNorm = dto.getEmail().trim().toLowerCase();

        if (votacion.getLimite() != null && LocalDateTime.now().isAfter(votacion.getLimite())) {
            throw new RuntimeException("La votación ya cerró.");
        }

        if (votacion.getPilotosVotacion() != null) {
            boolean pertenece = votacion.getPilotosVotacion().stream()
                .anyMatch(p -> p.getId().equals(idPiloto));
            if (!pertenece) {
                throw new RuntimeException("Ese piloto no pertenece a esta votación.");
            }
        }

        VotacionIndividual vi = new VotacionIndividual();
        vi.setNombrePublico(dto.getNombrePublico().trim());
        vi.setEmail(emailNorm);
        vi.setVotacion(votacion);
        vi.setPilotoVotado(piloto);
         vi.setUsuario(null);

        _votacionIndividualDAO.CrearVotacionIndividual(vi);

        return votacion.getPermalink();
    }
    
    @Override
    public List<PilotoResultadoDto> contarVotosPorPiloto(Long votacionId){
        return _votacionIndividualDAO.contarVotosPorPiloto(votacionId);
    }

    @Override
    public long countUsuariosUnicosEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualDAO.countUsuariosUnicosEnRango(from, to);
    }

    @Override
    public long countEmailsUnicosEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualDAO.countEmailsUnicosEnRango(from, to);
    }

    @Override
    public List<Object[]> votosPorVotacionEnRango(LocalDateTime from, LocalDateTime to) {
       return _votacionIndividualDAO.votosPorVotacionEnRango(from, to);
    }

    @Override
    public long countVotacionesDistintasConVotos(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualDAO.countVotacionesDistintasConVotos(from, to);
    }

    @Override
    public List<Object[]> votosPorPilotoEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualDAO.votosPorPilotoEnRango(from, to);
    }

    @Override
    public List<Object[]> votosPorEmailEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualDAO.votosPorEmailEnRango(from, to);
    }

    @Override
    public List<Object[]> ultimosVotosEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualDAO.ultimosVotosEnRango(from, to);
    }

    @Override
    public long countVotosEnRango(LocalDateTime from, LocalDateTime to) {
        return _votacionIndividualDAO.countVotosEnRango(from, to);
    }
    
    @Override
    public void eliminarVoto(VotacionIndividual voto){
        _votacionIndividualDAO.eliminarVoto(voto);
    }

    @Override
    public VotacionIndividual ObtenerVotacionIndividualPorVotacionIdYUsuarioId(Long votacionId, Integer usuarioId) {
        return _votacionIndividualDAO.ObtenerVotacionIndividualPorVotacionIdYUsuarioId(votacionId, usuarioId);
    }

    @Override
    public List<Object[]> rankingPilotosPorEquipo(Integer equipoId) {
        return _votacionIndividualDAO.rankingPilotosPorEquipo(equipoId);
    }
    
    
}
