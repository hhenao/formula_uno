/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDateTime;

/**
 *
 * @author Jordy
 */
@Entity
@Table(name = "votacion_individual", schema = "f1hub", uniqueConstraints = @UniqueConstraint(columnNames={"email","id_votacion"}))
public class VotacionIndividual {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "id_votacion_individual")
    private Long idVotacionIndividual;
    private String nombrePublico;
    private String email;
    @ManyToOne
    @JoinColumn(name = "id_votacion", nullable=false)
    private Votacion votacion;
    @ManyToOne 
    @JoinColumn(name="id_piloto", nullable=false)
    private Piloto pilotoVotado; 
    @ManyToOne 
    @JoinColumn(name="id_usuario", nullable=true)
    private Usuario usuario;

    @Column(name = "fecha_voto", nullable = false, updatable = false)
    private LocalDateTime fechaVoto;
    
    public VotacionIndividual() {
    }

    public VotacionIndividual(String nombrePublico, String email, Votacion votacion, Piloto pilotoVotado, Usuario usuario) {
        this.nombrePublico = nombrePublico;
        this.email = email;
        this.votacion = votacion;
        this.pilotoVotado = pilotoVotado;
        this.usuario = usuario;
    }

    @PrePersist
    protected void onCreate() {
        this.fechaVoto = LocalDateTime.now();
    }
    
    public Long getIdVotacionIndividual() {
        return idVotacionIndividual;
    }

    public void setIdVotacionIndividual(Long idVotacionIndividual) {
        this.idVotacionIndividual = idVotacionIndividual;
    }

    public String getNombrePublico() {
        return nombrePublico;
    }

    public void setNombrePublico(String nombrePublico) {
        this.nombrePublico = nombrePublico;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Votacion getVotacion() {
        return votacion;
    }

    public void setVotacion(Votacion votacion) {
        this.votacion = votacion;
    }

    public Piloto getPilotoVotado() {
        return pilotoVotado;
    }

    public void setPilotoVotado(Piloto pilotoVotado) {
        this.pilotoVotado = pilotoVotado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

   

   
    
}
