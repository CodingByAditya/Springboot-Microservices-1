package com.aditya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@SpringBootApplication
@OpenAPIDefinition(
	    info = @Info(
	        title = "Student Open API",
	        version = "1.0.0",
	        description = "This is Swagger Open Api Documentation"
	    ),
	    servers = @Server(
	        url = "http://localhost:8081",
	        description = "This is the URL to access the Emp Management Application"
	    )
	)

public class CrudBoot20Application {

	public static void main(String[] args) {
		SpringApplication.run(CrudBoot20Application.class, args);
	}

}
