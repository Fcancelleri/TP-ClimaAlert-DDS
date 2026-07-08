package ar.edu.utn.frba.ddsi.clima.repositories.alertas.impl;

import ar.edu.utn.frba.ddsi.clima.models.entities.Alerta;
import ar.edu.utn.frba.ddsi.clima.repositories.GeneradorID;
import ar.edu.utn.frba.ddsi.clima.repositories.alertas.AlertaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AlertaRepositoryImpl implements AlertaRepository {
    private final List<Alerta> alertasHistoricas = new ArrayList<>();
    private final GeneradorID generadorId = new GeneradorID(1L);

    @Override
    public Alerta consultarUltimaAlerta(){
        return alertasHistoricas.getLast();
    }

    @Override
    public List<Alerta> obtenerTodos(){
        return alertasHistoricas;
    }

    @Override
    public Alerta obtenerAlertaEnPosicion(Integer posicion){
        return alertasHistoricas.get(posicion);
    }

    @Override
    public void guardarAlerta(Alerta alerta) {
        if (alerta.getIdAlerta() == null) {
            alerta.setIdAlerta(generadorId.siguiente());
            alertasHistoricas.add(alerta);
        }
        eliminarAlerta(alerta);
        alertasHistoricas.add(alerta);
    }

    public void eliminarAlerta(Alerta alerta){
        if (alerta.getIdAlerta() == null) {
            return;
        }
        alertasHistoricas.removeIf(unaAlerta -> unaAlerta.getIdAlerta().equals(alerta.getIdAlerta()));
    }
}
