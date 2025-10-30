package DI_Field_Based_InterfaceReferenceVariable;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.ApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(MyConfig.class);
		Person per = ac.getBean("person", Person.class);
		per.use();
	}
}
