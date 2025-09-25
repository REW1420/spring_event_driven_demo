package com.example.spring_event_driven_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync

public class SpringEventDrivenDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringEventDrivenDemoApplication.class, args);
	}

}
