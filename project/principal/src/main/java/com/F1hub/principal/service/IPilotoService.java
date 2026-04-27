package com.F1hub.principal.service;

import com.F1hub.principal.model.Piloto;
import java.util.List;

/**
 *
 * @author Zihao He
 */
public interface IPilotoService {
    void CrearPiloto(Piloto crearPilotoDto);
    void ModificarPiloto(Piloto pilotoDto);
    List<Piloto> ObtenerTodos();
    boolean EsNumeroDorsalValido (String dorsal);
    Piloto getPilotoByIdYEquipoId(Integer equipoId, Long pilotoId);
}
