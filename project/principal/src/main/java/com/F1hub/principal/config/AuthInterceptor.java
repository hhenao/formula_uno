package com.F1hub.principal.config;

/**
 *
 * @author Hernan Andres Henao Camelo
 */

import com.F1hub.principal.model.Enum.Rol;
import com.F1hub.principal.model.Usuario;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest req,
                             HttpServletResponse res,
                             Object handler) throws Exception {

        // IMPORTANTE: servletPath NO incluye context-path
        String path = req.getServletPath();   // ej: /usuario/login
        Usuario u = (Usuario) req.getSession().getAttribute("usuario");

        // ===== RUTAS PÚBLICAS (NO SE INTERCEPTAN) =====
        if (path.equals("/") ||
            path.startsWith("/usuario/login") ||
            path.startsWith("/usuario/registro") ||
            path.startsWith("/votacion/listadoTodasVotaciones") ||
            path.startsWith("/votacion/ver") ||    
            path.startsWith("/votacionIndividual") ||  
            path.startsWith("/circuito/lista") ||     
            path.startsWith("/circuito/uploads") ||     
            path.startsWith("/calendario/lista") || 
            path.startsWith("/equipos/uploads") ||   
            path.startsWith("/equipos/listar") ||  
            path.startsWith("/equipos/pilotos") ||
            path.startsWith("/noticias/uploads") ||
            path.startsWith("/noticias/ver") ||
            path.startsWith("/error") ||
            path.startsWith("/css/") ||
            path.startsWith("/js/") ||
            path.startsWith("/images/") ||
            path.startsWith("/webjars/")) {
            return true;
        }

        // ===== SI NO HAY SESIÓN, AL LOGIN =====
        if (u == null) {
            res.sendRedirect(req.getContextPath() + "/?msg=login");
            return false;
        }

        // ===== SI NO ESTÁ VALIDADO, BLOQUEAR ZONA PRIVADA =====
        if (!Boolean.TRUE.equals(u.getValidado())) {
            res.sendRedirect(req.getContextPath() + "/?msg=noval");
            return false;
        }

        //if (path.startsWith("/votacionIndividual/eliminar"))
        
        //{            
        //    if (!Rol.AFICIONADO.toString().equals(u.getRol())) {
        //        res.sendRedirect(req.getContextPath() + "/usuario/login?error=permiso");
        //        return false;
        //    }
        //}
        
        
        // ===== RUTAS SOLO ADMIN =====
        if (path.startsWith("/usuario/pendientes") ||
            path.startsWith("/usuario/aprobar") ||
            path.startsWith("/usuario/noapto") ||
            path.startsWith("/usuario/listar") ||
            path.startsWith("/usuario/admin") ||
            path.startsWith("/votacion/crearView") ||
            path.startsWith("/votacion/registrarVotacion")  ||
            path.startsWith("/votacion/editar") || 
            path.startsWith("/votacion/eliminar") ||
            path.startsWith("/circuito/gestion")  ||  
            path.startsWith("/circuito/nuevo")  ||  
            path.startsWith("/circuito/editar")  ||  
            path.startsWith("/circuito/eliminar") ||
            path.startsWith("/calendario/gestion")  ||  
            path.startsWith("/calendario/nuevo")  ||  
            path.startsWith("/calendario/eliminar")  ||
            path.startsWith("/calendario/editar")   ||
            path.startsWith("/noticias/crear") || 
            path.startsWith("/noticias/editar") || 
            path.startsWith("/noticias/eliminar") ||
            path.startsWith("/noticias") ||
            path.startsWith("/reportes")
                ) {

            if (!"ADMIN".equals(u.getRol())) {
                res.sendRedirect(req.getContextPath() + "/usuario/login?error=permiso");
                return false;
            }
        }
        
        // ===== RUTAS SOLO RESPONSABLE =====
        if (path.startsWith("/piloto/crear") ||
            path.startsWith("/piloto/lista") ||
            path.startsWith("/equipos/mis") || 
            path.startsWith("/equipos/editar") || 
            path.startsWith("/equipos/eliminar") ||
            path.startsWith("/equipos/simulacion") ||
            path.startsWith("/equipos") 
                ) {

            if (!Rol.RESPONSABLE.toString().equals(u.getRol())) {
                res.sendRedirect(req.getContextPath() + "/usuario/login?error=permiso");
                return false;
            }
        }
        

        return true;
    }
}
