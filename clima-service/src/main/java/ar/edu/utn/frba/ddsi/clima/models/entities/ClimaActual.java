package ar.edu.utn.frba.ddsi.clima.models.entities;
import lombok.Data;

@Data
public class ClimaActual {
    private Long idClima;
    private String ultimaActualizacion;
    private Double temperaturaCelsius;
    private Integer humedad;

    public ClimaActual(String ultimaActualizacion,Double temperaturaCelsius,Integer humedad) {
        this.ultimaActualizacion = ultimaActualizacion;
        this.temperaturaCelsius = temperaturaCelsius;
        this.humedad = humedad;
    }


}
