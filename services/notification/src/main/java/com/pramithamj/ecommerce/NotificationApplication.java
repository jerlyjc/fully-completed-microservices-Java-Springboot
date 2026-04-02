package com.pramithamj.ecommerce;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.google.common.util.concurrent.Service;
import com.pramithamj.ecommerce.email.EmailService;

@SpringBootApplication
public class NotificationApplication {

	
	
	public static void main(String[] args) {
		SpringApplication.run(NotificationApplication.class, args);
		
	}

	
}
