package com.jsp.ConfiguraitionClass;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.ApplicationContext;
public class DriverClass {
	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(MyConfig.class);
		System.out.println(ac.getBean("person", Person.class));
	}
}
