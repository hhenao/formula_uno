/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;

import com.F1hub.principal.Dto.VotacionSimpleDto;
import com.F1hub.principal.model.Coche;
import com.F1hub.principal.model.Votacion;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Jordy
 */
@Repository
public class VotacionDAOImp implements IVotacionDAO{

    @Autowired
    private IVotacionJPA _votacionJPA;
    
    @Override
    public void CrearVotacion(Votacion votacion) {
       _votacionJPA.save(votacion);        
    }
    
    @Override
    public void ActualizarVotacion(Votacion votacion) {
       _votacionJPA.save(votacion);        
    }

    @Override
    public Votacion ObtenerVotacionPorId(Long id) {
      return _votacionJPA.findById(id).orElseThrow(() -> new RuntimeException("No se ha encontrado la votacion"));
    }

    @Override
    public Votacion ObtenerVotacionPorPermalink(String permalink) {
        return _votacionJPA.ObtenerVotacionPorPermalink(permalink);
    }

    @Override
    public List<VotacionSimpleDto> ObtenerTodasVotaciones() {
        return _votacionJPA.ObtenerTodasVotaciones();
    }

    @Override
    public List<Votacion> ObtenerTodasVotacionesActivas() {
        return _votacionJPA.ObtenerTodasVotacionesActivas();
    }

    @Override
    public List<Votacion> findVotacionesRelacionadasPorEquipo(Integer equipoId) {
        return _votacionJPA.findVotacionesRelacionadasPorEquipo(equipoId);
    }
    
}
