package jsp.sprincore.reference_variable;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory beanFactory = new ClassPathXmlApplicationContext("myConfig.xml");
		Car car = beanFactory.getBean("myCar", Car.class);
		car.start();
	}
}
