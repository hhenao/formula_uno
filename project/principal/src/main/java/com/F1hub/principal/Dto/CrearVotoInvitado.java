/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 *
 * @author Jordy
 */
public class CrearVotoInvitado {
    private String nombrePublico;
    
    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Ingrese un Email valido, por ejemplo: micorreo@dominio.com")
    @Size(max = 100, message = "Maximo de 100 caracteres")
    private String email;

    public CrearVotoInvitado() {
    }

    public CrearVotoInvitado(String nombrePublico, String email) {
        this.nombrePublico = nombrePublico;
        this.email = email;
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
    
    
    
}
