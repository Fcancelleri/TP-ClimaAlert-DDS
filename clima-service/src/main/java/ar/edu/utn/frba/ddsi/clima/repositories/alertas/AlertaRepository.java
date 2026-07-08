package ar.edu.utn.frba.ddsi.clima.repositories.alertas;

import ar.edu.utn.frba.ddsi.clima.models.entities.Alerta;

import java.util.List;

public interface AlertaRepository {
    Alerta consultarUltimaAlerta();
    void guardarAlerta(Alerta alerta);
    void eliminarAlerta(Alerta alerta);
    Alerta obtenerAlertaEnPosicion(Integer posicion);
    public List<Alerta> obtenerTodos();
}
