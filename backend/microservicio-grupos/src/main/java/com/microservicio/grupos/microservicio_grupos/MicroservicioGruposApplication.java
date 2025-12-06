package com.microservicio.grupos.microservicio_grupos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MicroservicioGruposApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicioGruposApplication.class, args);
	}

}
