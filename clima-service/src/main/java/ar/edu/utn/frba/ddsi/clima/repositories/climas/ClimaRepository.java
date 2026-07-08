package ar.edu.utn.frba.ddsi.clima.repositories.climas;

import ar.edu.utn.frba.ddsi.clima.models.entities.ClimaActual;

public interface ClimaRepository {
    ClimaActual consultarUltimaActualizacionDelClima();
    void actualizarClima(ClimaActual clima);
    void eliminarClima(ClimaActual clima);
}
