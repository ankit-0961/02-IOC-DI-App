package in.ashokit.main;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

import in.ashokit.beans.Car;

public class App {

	public static void main(String[] args) {
		
		System.out.println("Application context Started....");
		
		ApplicationContext context =new ClassPathXmlApplicationContext("Beans.xml");
	     Car car =	context.getBean(Car.class);
	     car.drive();
		}

}
