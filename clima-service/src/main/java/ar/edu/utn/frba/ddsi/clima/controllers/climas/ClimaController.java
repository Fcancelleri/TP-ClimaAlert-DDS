package ar.edu.utn.frba.ddsi.clima.controllers.climas;

import ar.edu.utn.frba.ddsi.clima.dto.climas.ClimaActualCreacion;
import ar.edu.utn.frba.ddsi.clima.services.climas.ClimaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/climas")
public class ClimaController{
    private final ClimaService climaService;

    public ClimaController(ClimaService climaService) {
        this.climaService = climaService;
    }

    @GetMapping("/climaActual")
    public ClimaActualCreacion actualizarClima(){
        return climaService.actualizarClima();
    }

    @GetMapping("/ultimaActualizacion")
    public ClimaActualCreacion analizarClima(){
        return climaService.analizarUltimaActualizacion();
    }
}
