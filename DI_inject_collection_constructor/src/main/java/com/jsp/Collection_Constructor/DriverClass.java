package com.jsp.Collection_Constructor;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Library lib1 = factory.getBean("myLibrary1", Library.class);
		System.out.println(lib1);
		
		Library lib2 = factory.getBean("myLibrary2", Library.class);
		System.out.println(lib2);
	}

}
