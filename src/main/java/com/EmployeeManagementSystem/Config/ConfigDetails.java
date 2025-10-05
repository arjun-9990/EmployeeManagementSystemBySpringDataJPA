package com.EmployeeManagementSystem.Config;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigDetails {
	
	@Bean
	public Scanner getScanner() {
		return new Scanner(System.in);
	}

}
