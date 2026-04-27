/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Jorge Cáceres
 */

package com.F1hub.principal.DAO;
import com.F1hub.principal.model.Noticia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface INoticiasJPA extends JpaRepository<Noticia, Long> {
    Noticia findByPermalink(String permalink);
}

