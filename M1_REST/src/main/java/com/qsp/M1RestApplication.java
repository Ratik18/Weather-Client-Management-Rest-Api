package com.qsp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "M1 REST API", version = "1.0", description = "Documentation M1 REST API v1.0"))
@EnableAspectJAutoProxy
@EnableCaching
@EnableJpaAuditing
@EnableAsync
public class M1RestApplication {

	public static void main(String[] args) {
		SpringApplication.run(M1RestApplication.class, args);
	}

}
