package com.example.HospitalDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDiscoveryClient
public class HospitaldemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitaldemoApplication.class, args);
	}

}