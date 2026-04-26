package com.universidad.msmascotas.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

// ═══════════════════════════════════════════════════
// DIFERENCIA CON RESTTEMPLATE (clase anterior):
//
//   RestTemplate → new RestTemplate() sin URL base.
//     La URL completa se construye en cada llamada del Service.
//
//   WebClient → se configura con baseUrl UNA SOLA VEZ aquí.
//     En el Service solo se indica la ruta relativa.
//     Ejemplo: .uri("/api/especialidades/{id}", id)
//
// @Value inyecta el valor de ms.especialidades.url
// definido en application.properties.
// ═══════════════════════════════════════════════════
@Configuration
public class AppConfig {

    @Value("${ms.especialidades.url}")
    private String especialidadesUrl;

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(especialidadesUrl)   // http://localhost:8081
                .build();
    }
}
