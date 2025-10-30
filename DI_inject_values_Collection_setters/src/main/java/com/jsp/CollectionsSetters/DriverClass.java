package com.jsp.CollectionsSetters;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Student s = factory.getBean("myStudent", Student.class);
		System.out.println(s);
		
	}
}
