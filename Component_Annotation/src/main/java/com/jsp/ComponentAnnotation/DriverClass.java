package com.jsp.ComponentAnnotation;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.beans.factory.BeanFactory;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Person p = factory.getBean("person", Person.class);
		Book b = factory.getBean("book", Book.class);
		System.out.println("Person: "+p);
		System.out.println("Book: "+b);
	}
}
