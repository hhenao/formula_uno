package com.F1hub.principal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Hernan Andres Henao
 */
@Entity
@Table(name = "usuario", schema = "f1hub")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;
    
    @NotBlank(message = "El nombre es obligatorio.")
    @Size(max = 100, message = "Maximo de 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;
    
    @NotBlank(message = "El usuario es obligatorio")
    @Size(max = 50, message = "Maximo de 50 caracteres")
    @Column(nullable = false, length = 50)
    private String usuario;  // nombre de usuario (login)
    
    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Ingrese un Email valido, por ejemplo: micorreo@dominio.com")
    @Size(max = 100, message = "Maximo de 100 caracteres")
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, max = 255)
    @Column(name = "contrasena", nullable = false, length = 255)
    private String contrasena;

    @Column(nullable = false, length = 20)
    private String rol; // ADMIN, RESPONSABLE, AFICIONADO

    @Column(nullable = false)
    private Boolean validado = false;
    
    @ManyToMany(mappedBy = "responsables")
    private Set<Equipo> equiposResponsable = new HashSet<>();
    

    // ===== Getters & Setters =====

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public Boolean getValidado() { return validado; }
    public void setValidado(Boolean validado) { this.validado = validado; }

    public Set getEquiposResponsable() {
        return equiposResponsable;
    }

    public void setEquiposResponsable(Set equiposResponsable) {
        this.equiposResponsable = equiposResponsable;
    }
    
    
    
}
