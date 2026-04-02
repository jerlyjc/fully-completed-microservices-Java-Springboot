package com.pramithamj.ecommerce.email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestAsync {
	@Autowired
	EmailService service;
	
	public TestAsync() {
		System.out.println(Thread.currentThread().getName());
		service.test();
	}

}
