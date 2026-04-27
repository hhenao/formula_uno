/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.Dto;

import jakarta.persistence.Column;
import java.math.BigDecimal;
import java.util.UUID;

/**
 *
 * @author Jordy
 */

public class CocheDto {
    private Long idAuto;
    private String nombre;
    private String codigo;
    private BigDecimal ersCurvaLenta;
    private BigDecimal ersCurvaMedia;
    private BigDecimal ersCurvaRapida;
    private BigDecimal consumo;

    public CocheDto() {
    }    

    public CocheDto(Long idAuto, String nombre, String codigo, BigDecimal ersCurvaLenta, BigDecimal ersCurvaMedia, BigDecimal ersCurvaRapida, BigDecimal consumo) {
        this.idAuto = idAuto;
        this.nombre = nombre;
        this.codigo = codigo;
        this.ersCurvaLenta = ersCurvaLenta;
        this.ersCurvaMedia = ersCurvaMedia;
        this.ersCurvaRapida = ersCurvaRapida;
        this.consumo = consumo;
    }

    public Long getIdAuto() {
        return idAuto;
    }

    public void setIdAuto(Long idAuto) {
        this.idAuto = idAuto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public BigDecimal getErsCurvaLenta() {
        return ersCurvaLenta;
    }

    public void setErsCurvaLenta(BigDecimal ersCurvaLenta) {
        this.ersCurvaLenta = ersCurvaLenta;
    }

    public BigDecimal getErsCurvaMedia() {
        return ersCurvaMedia;
    }

    public void setErsCurvaMedia(BigDecimal ersCurvaMedia) {
        this.ersCurvaMedia = ersCurvaMedia;
    }

    public BigDecimal getErsCurvaRapida() {
        return ersCurvaRapida;
    }

    public void setErsCurvaRapida(BigDecimal ersCurvaRapida) {
        this.ersCurvaRapida = ersCurvaRapida;
    }

    public BigDecimal getConsumo() {
        return consumo;
    }

    public void setConsumo(BigDecimal consumo) {
        this.consumo = consumo;
    }
       
    
    
}
