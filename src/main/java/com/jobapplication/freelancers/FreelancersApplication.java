package com.jobapplication.freelancers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@SpringBootApplication
public class FreelancersApplication {

	public static void main(String[] args) {
		SpringApplication.run(FreelancersApplication.class, args);
	}

}
