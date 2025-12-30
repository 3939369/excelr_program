package spring_annotations;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
@ComponentScan(basePackages = {"spring_annotations_dto","spring_annotations"})
@Configuration
public class EmployeeConfig {

}
