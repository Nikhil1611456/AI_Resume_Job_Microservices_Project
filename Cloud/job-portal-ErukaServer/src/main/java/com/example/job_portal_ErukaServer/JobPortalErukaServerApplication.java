package com.example.job_portal_ErukaServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class JobPortalErukaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobPortalErukaServerApplication.class, args);
	}

}
