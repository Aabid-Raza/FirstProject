package com.example.springbootFirst;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SpringbootFirstApplication {
	public static void main(String[] args) {

	SpringApplication.run(SpringbootFirstApplication.class, args);
	

		System.out.println("hi aabid.");

	}

}
