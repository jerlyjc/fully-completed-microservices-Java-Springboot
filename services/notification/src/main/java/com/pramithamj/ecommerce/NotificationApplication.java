package com.pramithamj.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync // this annotation was added by me to make it invoke async methods async
public class NotificationApplication {

	
	
	public static void main(String[] args) {
		SpringApplication.run(NotificationApplication.class, args);
		
	}

	
}
