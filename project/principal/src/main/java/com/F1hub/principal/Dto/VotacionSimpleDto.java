/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.Dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author Jordy
 */
public class VotacionSimpleDto {
    private Long idVotacion;
    private String titulo;
    private String descripcion;
    private boolean activa;
    private LocalDateTime limite;

    public VotacionSimpleDto() {
    }

    public VotacionSimpleDto(Long idVotacion, String titulo, String descripcion, boolean activa, LocalDateTime limite) {
        this.idVotacion = idVotacion;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.activa = activa;
        this.limite = limite;
    }

    public Long getIdVotacion() {
        return idVotacion;
    }

    public void setIdVotacion(Long idVotacion) {
        this.idVotacion = idVotacion;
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

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public LocalDateTime getLimite() {
        return limite;
    }

    public void setLimite(LocalDateTime limite) {
        this.limite = limite;
    }
    
    
    
}
