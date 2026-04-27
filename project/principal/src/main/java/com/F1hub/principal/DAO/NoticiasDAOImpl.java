/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.DAO;
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Repository;
import java.util.List; 
import com.F1hub.principal.model.Noticia;
import com.F1hub.principal.DAO.INoticiasJPA;
/**
 *
 * @author Jorge Cáceres
 */
@Repository
public class NoticiasDAOImpl implements INoticiasDAO {
    @Autowired 
    INoticiasJPA noticiasJPA;

    @Override
    public List<Noticia> listar() 
    { 
        return noticiasJPA.findAll(); 
    } 

    @Override
    public Noticia guardar(Noticia noticia) 
    { 
        return noticiasJPA.save(noticia); 
    } 

    public Noticia buscar(Long id) 
    { 
        return noticiasJPA.findById(id).orElse(null); 
    } 


    public void eliminar(Long id) 
    { 
        noticiasJPA.deleteById(id);
    }

}
