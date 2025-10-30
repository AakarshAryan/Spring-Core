package com.jsp.Object_Constructor;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Passenger pass = factory.getBean("myPassenger", Passenger.class);
		pass.travel();
	}
}
