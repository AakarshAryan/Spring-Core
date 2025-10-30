package com.jsp.BeanAnnotation;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.jsp.BeanAnnotation")
public class MyConfig {
	@Bean("scanner")
	public Scanner getScanner() {
		return new Scanner(System.in);
	}
	
	@Bean("stdent")
	public Student getStudent() {
		return new Student();
	}
}
