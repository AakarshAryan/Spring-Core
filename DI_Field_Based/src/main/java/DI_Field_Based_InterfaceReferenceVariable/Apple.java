package DI_Field_Based_InterfaceReferenceVariable;

import org.springframework.stereotype.Component;

@Component
public class Apple implements Mobile {
	@Override
	public void ring() {
		System.out.println("Apple is Ringing........");
	}
}
