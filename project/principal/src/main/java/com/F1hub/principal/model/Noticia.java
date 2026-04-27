/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.model;

import com.F1hub.principal.model.Usuario;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "noticia", schema = "f1hub")
public class Noticia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_noticia")
    private Long id;

    @Column(unique = true)
    private String permalink;

    private String titulo;

    private String imagen;

    @Column(columnDefinition = "TEXT")
    private String texto;

    @Column(name = "fecha_publicacion")
    private LocalDate fechaPublicacion = LocalDate.now();

    // Relación N:1 con Usuario
    @ManyToOne
    @JoinColumn(name = "id_admin")
    private Usuario admin;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPermalink() { return permalink; }
    public void setPermalink(String permalink) { this.permalink = permalink; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public void setFechaPublicacion(LocalDate fechaPublicacion) { this.fechaPublicacion = fechaPublicacion; }

    public Usuario getAdmin() { return admin; }
    public void setAdmin(Usuario admin) { this.admin = admin; }
}

