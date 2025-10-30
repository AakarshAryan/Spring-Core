package com.jsp.BeanAnnotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		ApplicationContext acc = new AnnotationConfigApplicationContext(MyConfig.class);
		Student st = acc.getBean("student", Student.class);
		System.out.println(st);
		Scanner sc = acc.getBean("scanner", Scanner.class);
		System.out.println(sc);
	}
}
