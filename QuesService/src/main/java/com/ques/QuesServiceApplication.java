package com.ques;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class QuesServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuesServiceApplication.class, args);
	}

}
