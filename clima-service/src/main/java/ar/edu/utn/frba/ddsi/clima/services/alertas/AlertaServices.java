package ar.edu.utn.frba.ddsi.clima.services.alertas;

import ar.edu.utn.frba.ddsi.clima.dto.alertas.AlertaRespuestaSolicitud;

public interface AlertaServices {
    AlertaRespuestaSolicitud consultarUltimaAlerta();
    void guardarAlerta(AlertaRespuestaSolicitud alerta);
    void enviarNotificacionDeAlerta(String destinatario, AlertaRespuestaSolicitud alerta);
    Boolean corroboracionDeEnvioDeAlertaNoDuplicada();
}
