package ar.edu.utn.frba.ddsi.clima.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "weather-api")
@Data
public class RestApiClimaProperties {
    private String baseUrl;
    private String apikey;
}
