package com.cabs.cabs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class    CabsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CabsApplication.class, args);
	}

}
