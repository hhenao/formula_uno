/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jordy
 */
@Entity
@Table(name = "votacion", schema = "f1hub")
public class Votacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "id_votacion")
    private Long idVotacion;
    @Column(name = "permalink", nullable = false, length = 100)
    private String permalink;
    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;
    @Column(name = "descripcion", nullable = false, length = 500)
    private String descripcion;
    private LocalDateTime limite;
    @OneToMany(mappedBy = "votacion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VotacionIndividual> votos = new ArrayList<>();
    private boolean activa;
        
    @ManyToMany
    @JoinTable(
        name = "votacion_piloto",
        schema = "f1hub",
        joinColumns = @JoinColumn(name = "id_votacion"),
        inverseJoinColumns = @JoinColumn(name = "id_piloto")
    )
    public List<Piloto> pilotosVotacion;
    
    

    public Votacion() {
    }

    public Votacion(String permalink, String titulo, String descripcion, LocalDateTime limite, boolean activa, List<Piloto> pilotosVotacion) {
        this.permalink = permalink;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.limite = limite;
        this.activa = activa;
        this.pilotosVotacion = pilotosVotacion;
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

    public List<VotacionIndividual> getVotacionIndividual() {
        return votos;
    }

    public void setVotacionIndividual(List<VotacionIndividual> votacionIndividual) {
        this.votos = votacionIndividual;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public List<Piloto> getPilotosVotacion() {
        return pilotosVotacion;
    }

    public void setPilotosVotacion(List<Piloto> pilotosVotacion) {
        this.pilotosVotacion = pilotosVotacion;
    }


    
}
