package com.F1hub.principal.service;

import com.F1hub.principal.DAO.IPilotoDAO;
import com.F1hub.principal.model.Piloto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
/**
 *
 * @author Zihao He
 */
public class PilotoServiceImpl implements IPilotoService {
    @Autowired
    private IPilotoDAO _pilotoDAO;

    @Override
    public void CrearPiloto(Piloto crearPiloto) {
        _pilotoDAO.GuardarEntidad(crearPiloto);
    }

    @Override
    public void ModificarPiloto(Piloto piloto) {
        _pilotoDAO.GuardarEntidad(piloto);
    }

    @Override
    public List<Piloto> ObtenerTodos() {
        return _pilotoDAO.BuscarTodos();
    }

    @Override
    public boolean EsNumeroDorsalValido(String dorsal) {
        return _pilotoDAO.EsNumeroDorsalValido(dorsal);
    }

    @Override
    public Piloto getPilotoByIdYEquipoId(Integer equipoId, Long pilotoId) {
        return _pilotoDAO.getPilotoByIdYEquipoId(equipoId, pilotoId);
    }
}
