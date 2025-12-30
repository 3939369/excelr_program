package spring_annotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.Data;
import spring_annotations.dto.CompanyDto;
@Scope(value="prototype")
@Component
@Data
public class Employee {
// It is variable level annotation used to inject a value into object.
	@Value("omnath")
	private String name;
	 @Value("omnath@gmail.com")
	private String email;
	 @Value("4567789")
	private long mobile;

	 // It is variable level annotation used to inject an object into reference,
	 // the process is called autowiring/autoidening
	@Autowired
	private CompanyDto dto;
	

}
