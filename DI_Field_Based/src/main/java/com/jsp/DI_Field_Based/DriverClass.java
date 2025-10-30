package com.jsp.DI_Field_Based;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.ApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(MyConfig.class);
		Bank bank = ac.getBean("bank", Bank.class);
		bank.netBanking();
	}
}
