package com.jsp.DI_Field_Based;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Account {
	@Value(value = "Smith")
	String accHolder;
	
	@Value("42000")
	double balance;
	
	public void displayDetails() {
		System.out.println(accHolder);
		System.out.println(balance);
	}
}
