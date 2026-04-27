/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.controller;

import com.F1hub.principal.model.Circuito;
import com.F1hub.principal.model.Coche;
import com.F1hub.principal.model.Usuario;
import com.F1hub.principal.service.ICircuitoService;
import com.F1hub.principal.service.ICocheService;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Jordy
 */
@Controller
@RequestMapping("/equipos/simulacion")
public class SimulacionController {
    
    @Autowired
    private ICocheService _cocheService;
    
    @Autowired
    private ICircuitoService _circuitoService;
    
    private static final BigDecimal ERS_BATERIA_KWH = new BigDecimal("1.111"); 
    private static final BigDecimal ERS_MAX_POR_VUELTA_KWH = new BigDecimal("0.600");
    
    @GetMapping
    public String herramientas(HttpSession session) {
        return "equipos/simulacion/herramientas_simulacion";
    }
    
    
    @GetMapping("/combustible")
    public String combustibleForm(HttpSession session,Model model) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) return "redirect:/?msg=login";
        
        List<Coche> coches = _cocheService.findCochesDelEquipoDelUsuario(usuarioSesion.getIdUsuario());
        List<Circuito> circuitos = _circuitoService.buscarTodos();

        model.addAttribute("coches", coches);
        model.addAttribute("circuitos", circuitos);

        return "equipos/simulacion/combustible";
    }

    @PostMapping("/combustible")
    public String combustibleCalcular(@RequestParam("idAuto") Long idAuto,
                                      @RequestParam("idCircuito") Integer idCircuito,
                                      Model model,
                                      HttpSession session,
                                      RedirectAttributes ra) {
        try {
            
            Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
            if (usuarioSesion == null) return "redirect:/?msg=login";
            
            Coche coche = _cocheService.ObtenerCoche(idAuto);
            if(coche == null){
                new IllegalArgumentException("Coche no encontrado");
            }
            
            Circuito circuito = _circuitoService.buscarCircuitoPorId(idCircuito);
            if(circuito == null){
                 new IllegalArgumentException("Circuito no encontrado");
            }

            if (coche.getConsumo() == null || circuito.getLongitud() == null || circuito.getNumeroVueltas() == null) {
                throw new IllegalArgumentException("Faltan datos: consumo/longitud/número de vueltas");
            }
            
            //Longitud esta en metros, asi que convertimos a KM
            BigDecimal kmVuelta = circuito.getLongitud().divide(new BigDecimal(1000));

            // litrosPorVuelta = (consumoL100km / 100) * kmVuelta
            BigDecimal litrosPorVuelta = coche.getConsumo()
                    .divide(new BigDecimal("100"), 10, RoundingMode.HALF_UP)
                    .multiply(kmVuelta);

            BigDecimal vueltas = new BigDecimal(circuito.getNumeroVueltas());
            BigDecimal litrosCarrera = litrosPorVuelta.multiply(vueltas);

            // Redondeos para mostrar
            litrosPorVuelta = litrosPorVuelta.setScale(3, RoundingMode.HALF_UP);
            litrosCarrera = litrosCarrera.setScale(2, RoundingMode.HALF_UP);

            model.addAttribute("coches", _cocheService.findCochesDelEquipoDelUsuario(usuarioSesion.getIdUsuario()));
            model.addAttribute("circuitos", _circuitoService.buscarTodos());

            model.addAttribute("coche", coche);
            model.addAttribute("circuito", circuito);

            model.addAttribute("litrosPorVuelta", litrosPorVuelta);
            model.addAttribute("litrosCarrera", litrosCarrera);

            model.addAttribute("cocheSeleccionadoId", idAuto);
            model.addAttribute("circuitoSeleccionadoId", idCircuito);

            model.addAttribute("msgOk", "Simulación de combustible calculada correctamente.");

            return "equipos/simulacion/combustible";

        } catch (Exception ex) {
            ra.addFlashAttribute("msgError", ex.getMessage());
            ra.addFlashAttribute("cocheSeleccionadoId", idAuto);
            ra.addFlashAttribute("circuitoSeleccionadoId", idCircuito);
            return "redirect:/equipos/simulacion/combustible";
        }
    }
    
    @GetMapping("/ers")
    public String ersForm(Model model, HttpSession session) {

        
        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) return "redirect:/?msg=login";
        
        model.addAttribute("coches", _cocheService.findCochesDelEquipoDelUsuario(usuarioSesion.getIdUsuario()));
        model.addAttribute("circuitos", _circuitoService.buscarTodos());

        model.addAttribute("modos", ModoConduccion.values());

        return "equipos/simulacion/ers";
    }


    @PostMapping("/ers")
    public String ersCalcular(@RequestParam("idAuto") Long idAuto,
                              @RequestParam("idCircuito") Integer idCircuito,
                              @RequestParam("modo") ModoConduccion modo,
                              Model model,
                              HttpSession session,
                              RedirectAttributes ra) {
        try {
            
            Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
            if (usuarioSesion == null) return "redirect:/?msg=login";
            
            Coche coche = _cocheService.ObtenerCoche(idAuto);
            if(coche == null){
                new IllegalArgumentException("Coche no encontrado");
            }
            
            Circuito circuito = _circuitoService.buscarCircuitoPorId(idCircuito);
            if(circuito == null){
                 new IllegalArgumentException("Circuito no encontrado");
            }

            if (coche.getErsCurvaLenta() == null || coche.getErsCurvaMedia() == null || coche.getErsCurvaRapida() == null) {
                throw new IllegalArgumentException("Faltan datos ERS del coche (curva lenta/media/rápida).");
            }
            if (circuito.getCurvasLentas() == null || circuito.getCurvasMedias() == null || circuito.getCurvasRapidas() == null) {
                throw new IllegalArgumentException("Faltan datos de curvas del circuito (lentas/medias/rápidas).");
            }

            BigDecimal curvasLentas = new BigDecimal(circuito.getCurvasLentas());
            BigDecimal curvasMedias = new BigDecimal(circuito.getCurvasMedias());
            BigDecimal curvasRapidas = new BigDecimal(circuito.getCurvasRapidas());

            // baseKWh = sum(curvasTipo * ersTipo)
            BigDecimal baseKWh = curvasLentas.multiply(coche.getErsCurvaLenta())
                    .add(curvasMedias.multiply(coche.getErsCurvaMedia()))
                    .add(curvasRapidas.multiply(coche.getErsCurvaRapida()));

            // aplicar modo
            BigDecimal gananciaKWh = baseKWh.multiply(modo.getFactor());

            // límite por vuelta
            gananciaKWh = gananciaKWh.min(ERS_MAX_POR_VUELTA_KWH);

            // vueltas para cargar: ceil(bateria / ganancia)
            Integer vueltasParaCargar = null;
            if (gananciaKWh.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal div = ERS_BATERIA_KWH.divide(gananciaKWh, 10, RoundingMode.HALF_UP);
                vueltasParaCargar = div.setScale(0, RoundingMode.CEILING).intValueExact();
            }

            model.addAttribute("coches", _cocheService.findCochesDelEquipoDelUsuario(usuarioSesion.getIdUsuario()));
            model.addAttribute("circuitos", _circuitoService.buscarTodos());
            model.addAttribute("modos", ModoConduccion.values());

            model.addAttribute("coche", coche);
            model.addAttribute("circuito", circuito);

            model.addAttribute("modo", modo);
            model.addAttribute("baseKWh", baseKWh.setScale(3, RoundingMode.HALF_UP));
            model.addAttribute("gananciaKWh", gananciaKWh.setScale(3, RoundingMode.HALF_UP));
            model.addAttribute("bateriaKWh", ERS_BATERIA_KWH);
            model.addAttribute("maxPorVueltaKWh", ERS_MAX_POR_VUELTA_KWH);
            model.addAttribute("vueltasParaCargar", vueltasParaCargar);

            model.addAttribute("cocheSeleccionadoId", idAuto);
            model.addAttribute("circuitoSeleccionadoId", idCircuito);

            model.addAttribute("msgOk", "Simulación ERS calculada correctamente.");

            return "equipos/simulacion/ers";

        } catch (Exception ex) {
            ra.addFlashAttribute("msgError", ex.getMessage());
            ra.addFlashAttribute("cocheSeleccionadoId", idAuto);
            ra.addFlashAttribute("circuitoSeleccionadoId", idCircuito);
            ra.addFlashAttribute("modo", modo);
            return "redirect:/equipos/simulacion/ers";
        }
    }


    public enum ModoConduccion {
        AHORRADOR("Ahorrador", new BigDecimal("1.05")),
        NORMAL("Normal", new BigDecimal("0.75")),
        DEPORTIVO("Deportivo", new BigDecimal("0.40"));

        private final String label;
        private final BigDecimal factor;

        ModoConduccion(String label, BigDecimal factor) {
            this.label = label;
            this.factor = factor;
        }

        public String getLabel() { return label; }
        public BigDecimal getFactor() { return factor; }
    }
    

    
    
}
