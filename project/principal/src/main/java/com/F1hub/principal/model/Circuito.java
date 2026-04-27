/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Jorge Cáceres
 */
@Entity
@Table(name = "circuito" , schema = "f1hub")
@NamedQueries({
    @NamedQuery(name = "Circuito.findAll", query = "SELECT c FROM Circuito c"),
    @NamedQuery(name = "Circuito.findByIdCircuito", query = "SELECT c FROM Circuito c WHERE c.idCircuito = :idCircuito"),
    @NamedQuery(name = "Circuito.findByNombre", query = "SELECT c FROM Circuito c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "Circuito.findByCiudad", query = "SELECT c FROM Circuito c WHERE c.ciudad = :ciudad"),
    @NamedQuery(name = "Circuito.findByPais", query = "SELECT c FROM Circuito c WHERE c.pais = :pais"),
    @NamedQuery(name = "Circuito.findByImagen", query = "SELECT c FROM Circuito c WHERE c.imagen = :imagen"),
    @NamedQuery(name = "Circuito.findByNumeroVueltas", query = "SELECT c FROM Circuito c WHERE c.numeroVueltas = :numeroVueltas"),
    @NamedQuery(name = "Circuito.findByLongitud", query = "SELECT c FROM Circuito c WHERE c.longitud = :longitud"),
    @NamedQuery(name = "Circuito.findByCurvasLentas", query = "SELECT c FROM Circuito c WHERE c.curvasLentas = :curvasLentas"),
    @NamedQuery(name = "Circuito.findByCurvasMedias", query = "SELECT c FROM Circuito c WHERE c.curvasMedias = :curvasMedias"),
    @NamedQuery(name = "Circuito.findByCurvasRapidas", query = "SELECT c FROM Circuito c WHERE c.curvasRapidas = :curvasRapidas")})
public class Circuito implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_circuito")
    private Integer idCircuito;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "ciudad")
    private String ciudad;
    @Column(name = "pais")
    private String pais;
    @Column(name = "imagen", length = 255)
    private String imagen;
    @Column(name = "numero_vueltas")
    private Integer numeroVueltas;

    @Column(name = "longitud")
    private BigDecimal longitud;
    @Column(name = "curvas_lentas")
    private Integer curvasLentas;
    @Column(name = "curvas_medias")
    private Integer curvasMedias;
    @Column(name = "curvas_rapidas")
    private Integer curvasRapidas;
    @Column(name = "activo")
    private boolean activo;
    
    public Circuito() {
    }

    public Circuito(Integer idCircuito) {
        this.idCircuito = idCircuito;
    }

    public Circuito(Integer idCircuito, String nombre) {
        this.idCircuito = idCircuito;
        this.nombre = nombre;
    }

    public Integer getIdCircuito() {
        return idCircuito;
    }

    public void setIdCircuito(Integer idCircuito) {
        this.idCircuito = idCircuito;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Integer getNumeroVueltas() {
        return numeroVueltas;
    }

    public void setNumeroVueltas(Integer numeroVueltas) {
        this.numeroVueltas = numeroVueltas;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    public Integer getCurvasLentas() {
        return curvasLentas;
    }

    public void setCurvasLentas(Integer curvasLentas) {
        this.curvasLentas = curvasLentas;
    }

    public Integer getCurvasMedias() {
        return curvasMedias;
    }

    public void setCurvasMedias(Integer curvasMedias) {
        this.curvasMedias = curvasMedias;
    }

    public Integer getCurvasRapidas() {
        return curvasRapidas;
    }

    public void setCurvasRapidas(Integer curvasRapidas) {
        this.curvasRapidas = curvasRapidas;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCircuito != null ? idCircuito.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Circuito)) {
            return false;
        }
        Circuito other = (Circuito) object;
        if ((this.idCircuito == null && other.idCircuito != null) || (this.idCircuito != null && !this.idCircuito.equals(other.idCircuito))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.F1hub.principal.model.Circuito[ idCircuito=" + idCircuito + " ]";
    }
    
}
