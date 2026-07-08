package ar.edu.utn.frba.ddsi.clima.repositories.climas.impl;

import ar.edu.utn.frba.ddsi.clima.models.entities.ClimaActual;
import ar.edu.utn.frba.ddsi.clima.repositories.GeneradorID;
import ar.edu.utn.frba.ddsi.clima.repositories.climas.ClimaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ClimaRepositoryImpl implements ClimaRepository {
    private final List<ClimaActual> climasHistoricos = new ArrayList<>();
    private final GeneradorID generadorId = new GeneradorID(1L);

    @Override
    public ClimaActual consultarUltimaActualizacionDelClima(){
        if(climasHistoricos.isEmpty()){
            return null;
        }
        return climasHistoricos.getLast();
    }

    @Override
    public void actualizarClima(ClimaActual clima) {
        if (clima.getIdClima() == null) {
            clima.setIdClima(generadorId.siguiente());
            climasHistoricos.add(clima);
        }
        eliminarClima(clima);
        climasHistoricos.add(clima);
    }

    public void eliminarClima(ClimaActual clima){
        if (clima.getIdClima() == null) {
            return;
        }
        climasHistoricos.removeIf(climaActual -> climaActual.getIdClima().equals(clima.getIdClima()));
    }

}
