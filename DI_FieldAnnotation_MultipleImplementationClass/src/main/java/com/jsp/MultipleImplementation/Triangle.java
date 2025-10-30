package com.jsp.MultipleImplementation;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Triangle implements Shape {
	@Override
	public void side() {
		System.out.println("3 Sides");
	}
}
