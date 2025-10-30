package jsp.springcore.variableSetter;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.beans.factory.BeanFactory;

public class DriverClass {
	public static void main(String[] args) {
		BeanFactory beanFacctory = new ClassPathXmlApplicationContext("myConfig.xml");
		Student student = beanFacctory.getBean("myStudent", Student.class);
		System.out.println(student);
	}
}
