package com.excelR.spring_security.exception;

import java.sql.SQLIntegrityConstraintViolationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.excelR.spring_security.dto.ResponseStructure;
import com.excelR.spring_security.entity.User;

@RestControllerAdvice
public class GobalExceptionHandling{
	@Autowired
	ResponseStructure<String> rs;
	@ExceptionHandler(SQLIntegrityConstraintViolationException.class)
	public ResponseEntity<ResponseStructure<String>>sqlExceptionHandling(SQLIntegrityConstraintViolationException e){
		rs.setData(e.getMessage());
		rs.setStatus(HttpStatus.BAD_REQUEST.value());
		rs.setMessage("Can't Perfrom this operation ");
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.BAD_REQUEST);
	}
	
	

}
