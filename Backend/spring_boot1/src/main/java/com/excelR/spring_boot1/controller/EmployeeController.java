package com.excelR.spring_boot1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.excelR.spring_boot1.dao.EmployeeDao;
import com.excelR.spring_boot1.dto.Employee;
@CrossOrigin(origins="*",methods = {RequestMethod.POST , RequestMethod.DELETE,RequestMethod.PUT , RequestMethod.GET})
//@Controller
//@ResponseBody
@RestController
public class EmployeeController {
	@Autowired
	EmployeeDao dao;
	
	@PostMapping("/save")
//	http://localhost:8080/save
	public  ResponseEntity<Employee> saveEmployee(@RequestBody Employee e ) {
		e.setId(0);
		return  new ResponseEntity<Employee>(dao.saveEmployee(e),HttpStatus.CREATED);
	}
	
	
//// http://localhost:8080/testCase1
//@RequestMapping("/testCase1")
//	public void testCase1() {
//		System.out.println("Test Case1 is working....!!");
//	}
//@RequestMapping("/testCase2")
//// http://localhost:8080/testCase2
//public String testCase2(String s) {
//	s="Test case2 is working...!!!";
//	return s;
//	
//}


//@PostMapping("/save")
// http://localhost:8080/save
//public Employee saveEmployee(@RequestBody Employee e) {
//	System.out.println(e);
//	return e;
//}
@GetMapping("/fetchByID")

//http://localhost:8080/fetchByID?id=1
public Employee fetchEmployee(@RequestParam int id) {
//	System.out.println(id);
	
	return dao.fetchEmployee(id);
}


@DeleteMapping("/delete/{id}")
//http://localhost:8080/delete/1
public ResponseEntity <Employee>deleteEmployee(@PathVariable int id) {
	 
	return new ResponseEntity<Employee>(dao.deleteEmployee(id),HttpStatus.OK);
}
@PutMapping("/update")
//http://localhost:8080/update

public  ResponseEntity<Employee> updateEmployee(@RequestBody Employee e) {
	 
	return new ResponseEntity<Employee>(dao.updateEmployee(e),HttpStatus.OK);
	
}


@GetMapping("/fetchAll")
//http://localhost:8080/fetchAll
public List<Employee>fetchAll(){
	return dao.fetchAllEmployee();
}


@GetMapping("/fetchByEmail")
//http://loaclhost:8080/fetchByEmail?email=omnath@gmail.com
public Employee fetchEmployeeByEmail(@RequestParam String email) {
	return dao.fetchEmployeeByEmail(email);
}


}
