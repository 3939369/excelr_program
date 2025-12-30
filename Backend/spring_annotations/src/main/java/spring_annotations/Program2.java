package spring_annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import spring_annotations.controller.CompanyController;
import spring_annotations.dao.CompanyDao;
import spring_annotations.dto.CompanyDto;
import spring_annotations.service.CompantService;
import spring_annotations_dto.CompanyDto2;

public class Program2 {
	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(EmployeeConfig.class);
		// dto- data transfer object /enscapsulated class - @ Component
		System.out.println(ac.getBean(CompanyDto.class));
//  dao - data acess object -- database logic @ Repository
		
		 System.out.println(ac.getBean(CompanyDao.class));
// service --- bussiness logic -- @Service
		 System.out.println(ac.getBean(CompantService.class));
// controller -- ui logic -- @Controller  @RestController
		 System.out.println(ac.getBean(CompanyController.class));	
		 
		 System.out.println(ac.getBean(CompanyDto2.class));
	}

}
