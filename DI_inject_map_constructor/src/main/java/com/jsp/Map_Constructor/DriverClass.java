package com.jsp.Map_Constructor;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Restaurant res = factory.getBean("myRestaurant", Restaurant.class);
		System.out.println(res);
	}

}
