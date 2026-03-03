package com.jay;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.jay.model.EmployeeModel;

@SpringBootApplication
public class SbEmployeeAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbEmployeeAppApplication.class, args);
		
	
	}
	
	@Bean
	 ModelMapper getMapper() {
		return new ModelMapper();
	}
	
	@Bean
	 BCryptPasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}

}
