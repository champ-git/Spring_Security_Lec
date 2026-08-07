package com.eazybytes.springsection1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
//@ComponentScan("com.eazybytes.springsection1.controller")
public class EazyBankBackend {

	public static void main(String[] args) {
		SpringApplication.run(EazyBankBackend.class, args);
	}

}
