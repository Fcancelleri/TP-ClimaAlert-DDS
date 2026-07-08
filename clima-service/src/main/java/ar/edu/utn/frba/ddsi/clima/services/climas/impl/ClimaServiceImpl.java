package ar.edu.utn.frba.ddsi.clima.services.climas.impl;

import ar.edu.utn.frba.ddsi.clima.config.RestApiClimaProperties;
import ar.edu.utn.frba.ddsi.clima.dto.alertas.AlertaRespuestaSolicitud;
import ar.edu.utn.frba.ddsi.clima.dto.climas.ClimaActualCreacion;
import ar.edu.utn.frba.ddsi.clima.dto.climas.Current;
import ar.edu.utn.frba.ddsi.clima.models.entities.ClimaActual;
import ar.edu.utn.frba.ddsi.clima.repositories.climas.ClimaRepository;
import ar.edu.utn.frba.ddsi.clima.services.alertas.AlertaServices;
import ar.edu.utn.frba.ddsi.clima.services.climas.ClimaService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Service
public class ClimaServiceImpl implements ClimaService{
    private final ClimaRepository climaRepository;
    private final RestTemplate restTemplate;
    private final RestApiClimaProperties propiedades;
    private final AlertaServices alertaServices;

    public ClimaServiceImpl(ClimaRepository climaRepository, RestTemplate restTemplate, RestApiClimaProperties propiedades, AlertaServices alertaServices) {
        this.climaRepository = climaRepository;
        this.restTemplate = restTemplate;
        this.propiedades = propiedades;
        this.alertaServices = alertaServices;
    }

    public ClimaActualCreacion actualizarClima(){
        URI uri = UriComponentsBuilder.fromUriString(propiedades.getBaseUrl())
                        .path("/current.json")
                        .queryParam("key",propiedades.getApikey())
                        .queryParam("q","caba")
                        .build()
                        .toUri();
        ClimaActualCreacion climaActualCreacion = restTemplate.getForObject(uri, ClimaActualCreacion.class);
        ClimaActual clima = new ClimaActual(
                climaActualCreacion.getCurrent().getUltimaActualizacion(),
                climaActualCreacion.getCurrent().getTemperatura(),
                climaActualCreacion.getCurrent().getHumedad()
        );
        climaRepository.actualizarClima(clima);
        return climaActualCreacion;
    }

    public ClimaActualCreacion analizarUltimaActualizacion(){
        if(climaRepository.consultarUltimaActualizacionDelClima() == null){
            return null;
        }
        ClimaActual climaActual = climaRepository.consultarUltimaActualizacionDelClima();
        if(puedeGenerarAlerta(climaActual)){
            AlertaRespuestaSolicitud alerta = new AlertaRespuestaSolicitud(
                    climaActual.getUltimaActualizacion(),
                    climaActual.getTemperaturaCelsius(),
                    climaActual.getHumedad()
            );
            alertaServices.guardarAlerta(alerta);
            if(alertaServices.corroboracionDeEnvioDeAlertaNoDuplicada()){
                alertaServices.enviarNotificacionDeAlerta("fcancelleri13@gmail.com",alerta);
            }
        }
        return mapear(climaActual);
    }

    private Boolean puedeGenerarAlerta(ClimaActual clima){
        return clima.getTemperaturaCelsius() > 5 && clima.getHumedad() > 65;
    }


    private ClimaActualCreacion mapear(ClimaActual clima){
        Current currentAEnviar = new Current(
                clima.getUltimaActualizacion(),
                clima.getTemperaturaCelsius(),
                clima.getHumedad()
        );
        return new ClimaActualCreacion(
                currentAEnviar
        );
    }


}
