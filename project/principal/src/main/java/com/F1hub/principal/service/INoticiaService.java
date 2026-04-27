/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.service;
import com.F1hub.principal.model.Noticia;
import java.util.List;
/**
 *
 * @author Jorge Cáceres
 */

public interface INoticiaService {
    List<Noticia> listar(); 
    Noticia guardar(Noticia noticia);
    Noticia buscar(Long id);
    void eliminar(Long id);
}
