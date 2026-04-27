package com.F1hub.principal.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author Hernan Andres Henao
 */

@Entity
@Table(name = "equipo", schema = "f1hub")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipo")
    private Integer idEquipo;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 255)
    private String logo;

    @Column(length = 50)
    private String twitter;

    // Responsable principal (usuario)
    @ManyToOne
    @JoinColumn(name = "id_responsable_principal")
    private Usuario responsablePrincipal;   

    @ManyToMany
    @JoinTable(
        name = "equipo_responsable",
        schema = "f1hub",
        joinColumns = @JoinColumn(name = "id_equipo"),
        inverseJoinColumns = @JoinColumn(name = "id_usuario")
    )
    private Set<Usuario> responsables = new HashSet<>();

    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Coche> coches = new ArrayList<>();
    
    @OneToMany(mappedBy = "equipo")
    private List<Piloto> pilotos = new ArrayList<>();

    public Equipo() {
    }

    public Equipo(Integer idEquipo, String nombre, String logo, String twitter, Usuario responsablePrincipal) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.logo = logo;
        this.twitter = twitter;
        this.responsablePrincipal = responsablePrincipal;
    }

    // ====== Getters & Setters ======

    public Integer getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(Integer idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getTwitter() {
        return twitter;
    }

    public void setTwitter(String twitter) {
        this.twitter = twitter;
    }

    public Usuario getResponsablePrincipal() {
        return responsablePrincipal;
    }

    public void setResponsablePrincipal(Usuario responsablePrincipal) {
        this.responsablePrincipal = responsablePrincipal;
    }

    
    
    /*
    public List<Coche> getCoches() {
        return coches;
    }

    public void setCoches(List<Coche> coches) {
        this.coches = coches;
    }*/

    public Set<Usuario> getResponsables() {
        return responsables;
    }

    public void setResponsables(Set<Usuario> responsables) {
        this.responsables = responsables;
    }

    public List<Coche> getCoches() {
        return coches;
    }

    public void setCoches(List<Coche> coches) {
        this.coches = coches;
    }

    public List<Piloto> getPilotos() {
        return pilotos;
    }

    public void setPilotos(List<Piloto> pilotos) {
        this.pilotos = pilotos;
    }
    
    public void addResponsable(Usuario u) { 
        if(this.responsables == null)
            this.responsables = new HashSet<>();
        responsables.add(u); 
    }
    
    public void removeResponsable(Usuario u) { 
        responsables.remove(u); 
    }
    
    public void addCoche(Coche c) { 
        if(this.coches == null)
            coches = new ArrayList<>();
        coches.add(c); 
    }
    
    public void removeCoche(Coche c) { 
        coches.remove(c);
    }
    
    public void addPiloto(Piloto p) { 
        if(this.pilotos == null)
            pilotos = new ArrayList<>();
        pilotos.add(p);  
    }
    
    public void removePiloto(Piloto p) { 
        pilotos.remove(p); 
    }
}
