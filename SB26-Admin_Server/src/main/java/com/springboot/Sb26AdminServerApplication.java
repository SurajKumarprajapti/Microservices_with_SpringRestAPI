package com.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import de.codecentric.boot.admin.server.config.EnableAdminServer;

@SpringBootApplication
@EnableAdminServer
public class Sb26AdminServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(Sb26AdminServerApplication.class, args);
	}

}
