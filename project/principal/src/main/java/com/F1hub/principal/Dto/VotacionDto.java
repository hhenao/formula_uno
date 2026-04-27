/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.Dto;

import jakarta.persistence.Column;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author Jordy
 */
public class VotacionDto {
    private Long idVotacion;
    private String permalink;
    private String titulo;
    private String descripcion;
    private LocalDateTime limite;
    //TODO:
    //private List<PilotoDto> pilotos; 

    public VotacionDto() {
    }

    public VotacionDto(Long idVotacion, String permalink, String titulo, String descripcion, LocalDateTime limite) {
        this.idVotacion = idVotacion;
        this.permalink = permalink;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.limite = limite;
    }

    public Long getIdVotacion() {
        return idVotacion;
    }

    public void setIdVotacion(Long idVotacion) {
        this.idVotacion = idVotacion;
    }

    public String getPermalink() {
        return permalink;
    }

    public void setPermalink(String permalink) {
        this.permalink = permalink;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getLimite() {
        return limite;
    }

    public void setLimite(LocalDateTime limite) {
        this.limite = limite;
    }
    
    
    
}
