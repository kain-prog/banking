package com.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KainApplication {

	public static void main(String[] args) {

		System.out.println("Starting KainApplication...");
		SpringApplication.run(KainApplication.class, args);
	}

}
