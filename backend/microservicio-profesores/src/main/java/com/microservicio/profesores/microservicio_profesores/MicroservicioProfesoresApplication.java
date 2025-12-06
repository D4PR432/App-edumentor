package com.microservicio.profesores.microservicio_profesores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MicroservicioProfesoresApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicioProfesoresApplication.class, args);
	}

}
