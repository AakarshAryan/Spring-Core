package com.jsp.Map_Constructor;

import java.util.Map;

public class Restaurant {
	String name;
	String loc;
	Map<Integer,String> dishes;
	public Restaurant(String name, String loc, Map<Integer, String> dishes) {
		super();
		this.name = name;
		this.loc = loc;
		this.dishes = dishes;
	}
	@Override
	public String toString() {
		return "Restaurant [name=" + name + ", loc=" + loc + ", dishes=" + dishes + "]";
	}
	
	
}
