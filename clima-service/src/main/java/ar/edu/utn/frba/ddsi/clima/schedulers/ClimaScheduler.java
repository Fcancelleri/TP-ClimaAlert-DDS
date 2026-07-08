package ar.edu.utn.frba.ddsi.clima.schedulers;

import ar.edu.utn.frba.ddsi.clima.dto.climas.ClimaActualCreacion;
import ar.edu.utn.frba.ddsi.clima.services.climas.ClimaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaScheduler {
    private final ClimaService climaService;

    public ClimaScheduler(ClimaService climaService) {
        this.climaService = climaService;
    }

    @Scheduled(cron = "0 */5 * * * *")
    public ClimaActualCreacion recolectarInformacion(){
        System.out.println("EJECUTE EL RECOLECTAR INFORMACION");
        return climaService.actualizarClima();
    }

    @Scheduled(cron = "0 */1 * * * *")
    public ClimaActualCreacion realizarAnalisis(){
        System.out.println("EJECUTE EL REALIZAR ANALISIS");
        return climaService.analizarUltimaActualizacion();
    }
}
