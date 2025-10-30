package com.jsp.Object_Constructor;

public class Passenger {
	Ticket ticket;
	public void travel() {
		ticket.bookTicket();
		System.out.println("Passenger is Travelling");
	}
	public Passenger(Ticket ticket) {
		super();
		this.ticket = ticket;
	}
	
	
}
