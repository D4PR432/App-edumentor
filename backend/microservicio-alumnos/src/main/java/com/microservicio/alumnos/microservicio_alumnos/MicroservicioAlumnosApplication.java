package com.microservicio.alumnos.microservicio_alumnos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MicroservicioAlumnosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicioAlumnosApplication.class, args);
	}

}
