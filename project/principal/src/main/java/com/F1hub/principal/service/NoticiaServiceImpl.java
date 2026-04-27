/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.service;
import com.F1hub.principal.DAO.INoticiasDAO;
import com.F1hub.principal.model.Noticia;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
/**
 *
 * @author Jorge Cáceres
 */
@Service
public class NoticiaServiceImpl implements INoticiaService{
    @Autowired
    private INoticiasDAO noticiasDAO;
    
    @Override
    public List<Noticia> listar(){
        return noticiasDAO.listar();
    }
    
    @Override
    public Noticia guardar(Noticia noticia){
        return noticiasDAO.guardar(noticia);
    }
    
    @Override
    public Noticia buscar(Long id){
        return noticiasDAO.buscar(id);
    }
    
    @Override
    public void eliminar(Long id){
        noticiasDAO.eliminar(id);
    }
}
