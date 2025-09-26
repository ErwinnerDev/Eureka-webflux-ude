package com.eureka.webflux;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class EurekaWebfluxApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaWebfluxApplication.class, args);
	}

}
