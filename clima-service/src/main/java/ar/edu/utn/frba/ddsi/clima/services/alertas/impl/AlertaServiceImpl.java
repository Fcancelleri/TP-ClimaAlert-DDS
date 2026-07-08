package ar.edu.utn.frba.ddsi.clima.services.alertas.impl;

import ar.edu.utn.frba.ddsi.clima.dto.alertas.AlertaRespuestaSolicitud;
import ar.edu.utn.frba.ddsi.clima.models.entities.Alerta;
import ar.edu.utn.frba.ddsi.clima.repositories.alertas.AlertaRepository;
import ar.edu.utn.frba.ddsi.clima.services.alertas.AlertaServices;
import ar.edu.utn.frba.ddsi.clima.services.email.EmailService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AlertaServiceImpl implements AlertaServices {
    private final AlertaRepository alertaRepository;
    private final EmailService emailService;

    public AlertaServiceImpl(AlertaRepository alertaRepository, EmailService emailService) {
        this.alertaRepository = alertaRepository;
        this.emailService = emailService;
    }

    private AlertaRespuestaSolicitud mapear (Alerta alerta){
        return new AlertaRespuestaSolicitud(
                alerta.getUltimaActualizacion(),
                alerta.getTemperaturaCelsius(),
                alerta.getHumedad()
        );
    }

    @Override
    public AlertaRespuestaSolicitud consultarUltimaAlerta(){
        return mapear(alertaRepository.consultarUltimaAlerta());
    }

    @Override
    public void guardarAlerta(AlertaRespuestaSolicitud alerta){
        Alerta alertaAGuardar = new Alerta(
                alerta.getUltimaActualizacion(),
                alerta.getTemperatura(),
                alerta.getHumedad()
        );
        alertaRepository.guardarAlerta(alertaAGuardar);
    }

    public Boolean corroboracionDeEnvioDeAlertaNoDuplicada(){
        if(alertaRepository.obtenerTodos().size() == 1 ){
            System.out.println("ENTRE AL IF");
            return true;
        }
        String ultima = alertaRepository.consultarUltimaAlerta().getUltimaActualizacion();
        String anteultima = alertaRepository.obtenerAlertaEnPosicion(alertaRepository.obtenerTodos().size() - 2).getUltimaActualizacion();
        return !ultima.equals(anteultima);
    }

    @Override
    public void enviarNotificacionDeAlerta(String destinatario, AlertaRespuestaSolicitud alerta){
        String asunto = "ALERTA METEOROLÓGICA";
        String mensaje = "Se ha detectado una temperatura de " + alerta.getTemperatura()
                + "°C en CABA, superando los umbrales configurados.";
        emailService.enviarEmailSimple(destinatario, asunto, mensaje);
    }

}
