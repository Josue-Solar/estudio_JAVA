package com.universidad.msmascotas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Clase principal del microservicio ms-mascotas (Parte A - WebClient).
// No necesita anotaciones adicionales para usar WebClient.
@SpringBootApplication
public class MsMascotasApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsMascotasApplication.class, args);
    }
}
