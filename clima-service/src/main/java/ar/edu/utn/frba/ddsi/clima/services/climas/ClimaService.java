package ar.edu.utn.frba.ddsi.clima.services.climas;

import ar.edu.utn.frba.ddsi.clima.dto.climas.ClimaActualCreacion;

public interface ClimaService {
    ClimaActualCreacion actualizarClima();
    ClimaActualCreacion analizarUltimaActualizacion();
}
