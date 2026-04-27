/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.controller;

import com.F1hub.principal.model.Circuito;
import com.F1hub.principal.model.Coche;
import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Usuario;
import com.F1hub.principal.service.ICircuitoService;
import com.F1hub.principal.service.ICocheService;
import com.F1hub.principal.service.IEquipoService;
import com.F1hub.principal.service.IVotacionIndividualService;
import com.F1hub.principal.service.IVotacionService;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Jordy
 */
@Controller
@RequestMapping("/reportes")
public class ReportesController {
    
    private static final BigDecimal ERS_BATERIA_KWH = new BigDecimal("1.111");
    private static final BigDecimal ERS_MAX_POR_VUELTA_KWH = new BigDecimal("0.600");
    
    @Autowired
    private IVotacionIndividualService _votacionIndividualService;
    
    @Autowired
    private ICocheService _cocheService;
    
    @Autowired
    private ICircuitoService _circuitoService;
    
    @Autowired
    private IVotacionService _votacionService;
    
    @Autowired
    private IEquipoService _equipoService;
    
    @GetMapping
    public String reportesHome() {
        return "reportes/reportes";
    }
    
    @GetMapping("/votaciones")
    public String reporteVotaciones(
            @RequestParam(value = "from", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate from,
            @RequestParam(value = "to", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate to,
            Model model
    ) {
        // Defaults UI (por si el usuario entra sin filtros):
        model.addAttribute("from", from);
        model.addAttribute("to", to);

        // Si no hay rango, no calculamos nada todavía
        if (from == null || to == null) {
            model.addAttribute("hasData", false);
            return "reportes/votaciones";
        }

        // Si vienen invertidas, las reordenamos
        if (to.isBefore(from)) {
            LocalDate tmp = from;
            from = to;
            to = tmp;
            model.addAttribute("from", from);
            model.addAttribute("to", to);
        }

        // Convertimos rango por día a LocalDateTime (inclusivo)
        LocalDateTime fromDT = from.atStartOfDay();
        LocalDateTime toDT = LocalDateTime.of(to, LocalTime.MAX);

        // KPIs
        long totalVotos = _votacionIndividualService.countVotosEnRango(fromDT, toDT);
        long votacionesDistintas = _votacionIndividualService.countVotacionesDistintasConVotos(fromDT, toDT);
        long usuariosUnicos = _votacionIndividualService.countUsuariosUnicosEnRango(fromDT, toDT);
        long emailsUnicos = _votacionIndividualService.countEmailsUnicosEnRango(fromDT, toDT);

        // Tablas
        List<Object[]> votosPorVotacion = _votacionIndividualService.votosPorVotacionEnRango(fromDT, toDT);
        List<Object[]> votosPorPiloto = _votacionIndividualService.votosPorPilotoEnRango(fromDT, toDT);

        // Opcionales: top votantes + últimos votos
        List<Object[]> votosPorEmail = _votacionIndividualService.votosPorEmailEnRango(fromDT, toDT);
        List<Object[]> ultimosVotos = _votacionIndividualService.ultimosVotosEnRango(fromDT, toDT);

        // Piloto más votado (primer elemento del ranking)
        Object[] topPilotoRow = (votosPorPiloto != null && !votosPorPiloto.isEmpty()) ? votosPorPiloto.get(0) : null;

        model.addAttribute("hasData", true);

        model.addAttribute("totalVotos", totalVotos);
        model.addAttribute("votacionesDistintas", votacionesDistintas);
        model.addAttribute("usuariosUnicos", usuariosUnicos);
        model.addAttribute("emailsUnicos", emailsUnicos);

        model.addAttribute("votosPorVotacion", votosPorVotacion);
        model.addAttribute("votosPorPiloto", votosPorPiloto);

        model.addAttribute("topPilotoRow", topPilotoRow);

        model.addAttribute("votosPorEmail", votosPorEmail);
        model.addAttribute("ultimosVotos", ultimosVotos);

        return "reportes/votaciones";
    }
    
    @GetMapping("/ers")
    public String reporteErs(
            @RequestParam(value = "circuitoId", required = false) Integer circuitoId,
            @RequestParam(value = "modo", required = false, defaultValue = "NORMAL") ModoConduccion modo,
            Model model
    ) {
        // Datos para filtros
        List<Coche> coches = _cocheService.findAllByOrderByNombreAsc();
        List<Circuito> circuitos = _circuitoService.findByActivoTrueOrderByNombreAsc();

        model.addAttribute("coches", coches);
        model.addAttribute("circuitos", circuitos);
        model.addAttribute("modos", ModoConduccion.values());

        model.addAttribute("circuitoId", circuitoId);
        model.addAttribute("modo", modo);

        // Sin datos base
        if (coches.isEmpty() || circuitos.isEmpty()) {
            model.addAttribute("hasData", false);
            model.addAttribute("msgError", "No hay coches o circuitos activos para generar el reporte.");
            return "reportes/ers";
        }

        // Selección de circuito: si no viene, usa el primero activo
        final Integer circuitoIdFinal = circuitoId;

        Circuito circuitoSel = null;
        if (circuitoIdFinal != null) {
            circuitoSel = circuitos.stream()
                .filter(c -> Objects.equals(c.getIdCircuito(), circuitoIdFinal))
                .findFirst()
                .orElse(null);
        }


        if (circuitoSel == null) {
            circuitoSel = circuitos.get(0);
            circuitoId = circuitoSel.getIdCircuito();
            model.addAttribute("circuitoId", circuitoId);
        }

        // ====== Cálculo por coche (tabla) ======
        List<Object[]> filas = new ArrayList<>();

        BigDecimal sumGanancia = BigDecimal.ZERO;
        int capCount = 0;

        BigDecimal sumVueltas = BigDecimal.ZERO;
        int vueltasCount = 0;

        Object[] topRow = null;

        for (Coche coche : coches) {
            if (coche.getErsCurvaLenta() == null || coche.getErsCurvaMedia() == null || coche.getErsCurvaRapida() == null) {
                continue;
            }
            if (circuitoSel.getCurvasLentas() == null || circuitoSel.getCurvasMedias() == null || circuitoSel.getCurvasRapidas() == null) {
                continue;
            }

            BigDecimal baseKWh = baseErsPorVuelta(coche, circuitoSel);
            BigDecimal ganancia = baseKWh.multiply(modo.getFactor());

            boolean cap = ganancia.compareTo(ERS_MAX_POR_VUELTA_KWH) > 0;
            ganancia = ganancia.min(ERS_MAX_POR_VUELTA_KWH);

            Integer vueltas = vueltasParaCargar(ERS_BATERIA_KWH, ganancia);

            // KPIs
            sumGanancia = sumGanancia.add(ganancia);
            if (cap) capCount++;

            if (vueltas != null) {
                sumVueltas = sumVueltas.add(new BigDecimal(vueltas));
                vueltasCount++;
            }

            Object[] row = new Object[]{
                    coche,
                    baseKWh.setScale(3, RoundingMode.HALF_UP),
                    ganancia.setScale(3, RoundingMode.HALF_UP),
                    cap,
                    vueltas
            };
            filas.add(row);

            if (topRow == null) topRow = row;
            else {
                BigDecimal topGan = (BigDecimal) topRow[2];
                BigDecimal currGan = (BigDecimal) row[2];
                if (currGan.compareTo(topGan) > 0) topRow = row;
            }
        }

        if (filas.isEmpty()) {
            model.addAttribute("hasData", false);
            model.addAttribute("msgError", "No se pudo generar el reporte: faltan datos ERS en coches o curvas en el circuito.");
            return "reportes/ers";
        }

        // ====== KPIs finales ======
        BigDecimal mediaGanancia = sumGanancia
                .divide(new BigDecimal(filas.size()), 3, RoundingMode.HALF_UP);

        BigDecimal pctCap = new BigDecimal(capCount)
                .multiply(new BigDecimal("100"))
                .divide(new BigDecimal(filas.size()), 1, RoundingMode.HALF_UP);

        BigDecimal mediaVueltas = null;
        if (vueltasCount > 0) {
            mediaVueltas = sumVueltas
                    .divide(new BigDecimal(vueltasCount), 2, RoundingMode.HALF_UP);
        }

        model.addAttribute("hasData", true);
        model.addAttribute("circuitoSel", circuitoSel);

        model.addAttribute("mediaGananciaKWh", mediaGanancia);
        model.addAttribute("pctCap", pctCap);
        model.addAttribute("mediaVueltasCarga", mediaVueltas);

        model.addAttribute("capCount", capCount);
        model.addAttribute("totalCoches", filas.size());

        model.addAttribute("topRow", topRow);
        model.addAttribute("filas", filas);

        model.addAttribute("bateriaKWh", ERS_BATERIA_KWH);
        model.addAttribute("maxPorVueltaKWh", ERS_MAX_POR_VUELTA_KWH);

        return "reportes/ers";
    }

    private BigDecimal baseErsPorVuelta(Coche coche, Circuito circuito) {
        BigDecimal l = new BigDecimal(circuito.getCurvasLentas()).multiply(coche.getErsCurvaLenta());
        BigDecimal m = new BigDecimal(circuito.getCurvasMedias()).multiply(coche.getErsCurvaMedia());
        BigDecimal r = new BigDecimal(circuito.getCurvasRapidas()).multiply(coche.getErsCurvaRapida());
        return l.add(m).add(r);
    }

    private Integer vueltasParaCargar(BigDecimal bateriaKWh, BigDecimal gananciaKWh) {
        if (gananciaKWh == null || gananciaKWh.compareTo(BigDecimal.ZERO) <= 0) return null;
        BigDecimal div = bateriaKWh.divide(gananciaKWh, 10, RoundingMode.HALF_UP);
        return div.setScale(0, RoundingMode.CEILING).intValueExact();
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
    
    @GetMapping("/equipos")
    public String reporteEquipos(@RequestParam(required = false) Integer equipoId,
                                 HttpSession session,
                                 Model model) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) return "redirect:/?msg=login";

        model.addAttribute("equipos", _equipoService.buscarTodos());

        if (equipoId != null) {
            Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);
            if (equipo == null) {
                model.addAttribute("msgError", "Equipo no encontrado.");
                return "reportes/reporteEquipo";
            }

            model.addAttribute("equipoSel", equipo);
            model.addAttribute("votaciones", _votacionService.findVotacionesRelacionadasPorEquipo(equipoId));
            model.addAttribute("ranking", _votacionIndividualService.rankingPilotosPorEquipo(equipoId));
        }

        return "reportes/reporteEquipo";
    }

    @GetMapping("/equipos/{equipoId}")
    public String reporteEquipo(@PathVariable Integer equipoId) {
        return "redirect:/reportes/equipos?equipoId=" + equipoId;
    }
    
    
}
