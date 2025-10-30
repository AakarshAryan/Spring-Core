package com.jsp.CollectionsSetters;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Shop s = factory.getBean("myShop", Shop.class);
		System.out.println(s);
	}
}
