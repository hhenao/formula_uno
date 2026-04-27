/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.Dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author Jordy
 */
public class CrearVotacionDto {
    private String titulo;
    private String descripcion;
    private LocalDateTime limite;
    private List<Long> pilotosId;

    public CrearVotacionDto() {
    }

    public CrearVotacionDto(String titulo, String descripcion, LocalDateTime limite, List<Long> pilotosId) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.limite = limite;
        this.pilotosId = pilotosId;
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

    public List<Long> getPilotosId() {
        return pilotosId;
    }

    public void setPilotosId(List<Long> pilotosId) {
        this.pilotosId = pilotosId;
    }
    
    
}
