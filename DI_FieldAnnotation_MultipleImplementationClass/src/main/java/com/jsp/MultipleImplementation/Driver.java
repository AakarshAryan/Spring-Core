package com.jsp.MultipleImplementation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext acc = new AnnotationConfigApplicationContext(MyConfig.class);
		ShapeApp sapp = acc.getBean("shapeApp", ShapeApp.class);
		sapp.display();
	}
}
