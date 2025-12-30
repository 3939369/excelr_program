package com.excelR.spring_security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.excelR.spring_security.dao.UserDao;
import com.excelR.spring_security.dto.ResponseStructure;
import com.excelR.spring_security.entity.User;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	UserDao dao;
	@Autowired
	ResponseStructure<User> structure;
	
	
	
	
	@PostMapping("/register")
	// http://localhost:8080/register
	
	public ResponseEntity<ResponseStructure<User>>registerUser( @RequestBody User user){
		structure.setData(dao.saveUser(user));
		structure.setStatus(HttpStatus.CREATED.value());
		structure.setMessage(user.getName()+" data saved sucessfully");
		
		return new ResponseEntity<ResponseStructure<User>>(structure, HttpStatus.CREATED);
		
	}

}
