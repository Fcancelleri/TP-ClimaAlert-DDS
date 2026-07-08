package ar.edu.utn.frba.ddsi.clima.dto.climas;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Current {

    @JsonProperty("last_updated")
    private String ultimaActualizacion;

    @JsonProperty("temp_c")
    private Double temperatura;

    @JsonProperty("humidity")
    private Integer humedad;

}