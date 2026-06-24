package com.example.DoctorApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class DoctorAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(DoctorAppApplication.class, args);
	}
	
	@LoadBalanced
	@Bean
	public RestTemplate template()
	{
		return new RestTemplate();
	}
	
	@Bean
	public WebClient webClient()
	{
		return WebClient.builder().build();
	}
}
