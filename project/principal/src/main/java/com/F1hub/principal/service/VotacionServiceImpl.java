/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.service;

import com.F1hub.principal.DAO.IPilotoDAO;
import com.F1hub.principal.DAO.IVotacionDAO;
import com.F1hub.principal.Dto.CrearVotacionDto;
import com.F1hub.principal.Dto.VotacionDto;
import com.F1hub.principal.Dto.VotacionSimpleDto;
import com.F1hub.principal.model.Piloto;
import com.F1hub.principal.model.Votacion;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Jordy
 */
@Service
public class VotacionServiceImpl implements IVotacionService{
    
    @Autowired
    private IVotacionDAO _votacionDAO;
    
    @Autowired
    private IPilotoDAO _pilotoDAO;
    
    public void CrearVotacion(CrearVotacionDto dto) throws Exception{
        Votacion votacion = new Votacion();        
        
        votacion.setTitulo(dto.getTitulo());
        votacion.setDescripcion(dto.getDescripcion());
        votacion.setLimite(dto.getLimite());
        votacion.setActiva(true);
        votacion.setPermalink(CrearPermalink(dto.getTitulo()));     
        List<Piloto> pilotos = _pilotoDAO.ObtenerPiltosById(dto.getPilotosId());
        if(pilotos == null && pilotos.isEmpty()){
            throw new Exception("No se ha recuperado ningun piloto para asignar a la votacion.");
        }
        
        votacion.setPilotosVotacion(pilotos);        
        _votacionDAO.CrearVotacion(votacion);        
    }
    
    private String CrearPermalink(String titulo){
        return titulo;
    }
    
    @Override
    public void ModificarVotacion(VotacionSimpleDto dto) {
        Votacion votacion = _votacionDAO.ObtenerVotacionPorId(dto.getIdVotacion());
        votacion.setTitulo(dto.getTitulo());
        votacion.setDescripcion(dto.getDescripcion());
        votacion.setLimite(dto.getLimite());
        _votacionDAO.ActualizarVotacion(votacion);
    }

    @Override
    public void DeshabilitarVotacion(Long idVotacion) {
        Votacion votacion = _votacionDAO.ObtenerVotacionPorId(idVotacion);
        votacion.setActiva(false);
        _votacionDAO.ActualizarVotacion(votacion);
    }
    
    @Override
    public Votacion ObtenerVotacionPorPermalink(String permalink) {
        return  _votacionDAO.ObtenerVotacionPorPermalink(permalink);     
    }

    @Override
    public List<VotacionSimpleDto> ObtenerTodasVotaciones() {
        return _votacionDAO.ObtenerTodasVotaciones();
    }

    @Override
    public List<Votacion> ObtenerTodasVotacionesActivas() {
        return _votacionDAO.ObtenerTodasVotacionesActivas();
    }

    @Override
    public Votacion ObtenerVotacionPorId(Long id) {
        return _votacionDAO.ObtenerVotacionPorId(id);
    }

    @Override
    public List<Votacion> findVotacionesRelacionadasPorEquipo(Integer equipoId) {
        return _votacionDAO.findVotacionesRelacionadasPorEquipo(equipoId);
    }
    
}
