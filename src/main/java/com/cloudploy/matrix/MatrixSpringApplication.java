package com.cloudploy.matrix;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class MatrixSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(MatrixSpringApplication.class, args);
	}

	@GetMapping(value = "/", produces = "text/html")
	public String index() {
		return "<h1>cloudploy-matrix-spring</h1>";
	}

	@GetMapping("/health")
	public String health() {
		return "ok";
	}
}
