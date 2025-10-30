package com.jsp.DI_Field_Based;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Bank {
	@Autowired
	Account account;
	
	public void netBanking() {
		System.out.println("Net Banking Created");
		account.displayDetails();
	}
}
