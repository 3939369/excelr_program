package springBoot;

import org.springframework.beans.factory.BeanFactory;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

public class Program1 {
	
public static void main(String[] args) {
	for(int i=0;i<10;i++) {
	Animal animal=new Animal();
	System.out.println(animal);
	}
	System.out.println("------------------");
//	Resource r= new ClassPathResource("bean.xml");
//	 BeanFactory bf=new XmlBeanFactory(r);
	ApplicationContext bf= new ClassPathXmlApplicationContext("bean.xml");
	 System.out.println(bf);
	 System.out.println("------------------");
	 for(int i=0;i<10;i++) {
		 Animal a = bf.getBean(Animal.class);
		 System.out.println(a);
	 }
	  
	 Animal a = bf.getBean(Animal.class);
}
}
//@Data
@ToString
@Setter
@Getter 
@AllArgsConstructor 
class Animal{
	private int legs;
	private String name;
	private String color;
	
}
