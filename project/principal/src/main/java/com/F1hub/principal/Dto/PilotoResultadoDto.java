/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.Dto;

/**
 *
 * @author Jordy
 */
public class PilotoResultadoDto {
    private Long pilotoId;
    private String pilotoNombre;
    private long votos;

    public PilotoResultadoDto() {
    }

    public PilotoResultadoDto(Long pilotoId, String pilotoNombre, long votos) {
        this.pilotoId = pilotoId;
        this.pilotoNombre = pilotoNombre;
        this.votos = votos;
    }

    public Long getPilotoId() {
        return pilotoId;
    }

    public void setPilotoId(Long pilotoId) {
        this.pilotoId = pilotoId;
    }

    public String getPilotoNombre() {
        return pilotoNombre;
    }

    public void setPilotoNombre(String pilotoNombre) {
        this.pilotoNombre = pilotoNombre;
    }

    public long getVotos() {
        return votos;
    }

    public void setVotos(long votos) {
        this.votos = votos;
    }
    
    
    
}
