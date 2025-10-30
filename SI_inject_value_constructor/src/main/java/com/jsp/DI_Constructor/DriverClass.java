package com.jsp.DI_Constructor;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.beans.factory.BeanFactory;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Employee emp = factory.getBean("myEmployee", Employee.class);
		System.out.println(emp);
	}
}
