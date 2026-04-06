package com.yosiachrst.learn.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScans(
	{
		@ComponentScan("com.yosiachrst.learn.security.controller"),
		@ComponentScan("com.yosiachrst.learn.security.config")
	}
)
@EnableJpaRepositories("com.yosiachrst.learn.security.repository")
@EntityScan("com.yosiachrst.learn.security.entity")
public class SecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecurityApplication.class, args);
	}

}
