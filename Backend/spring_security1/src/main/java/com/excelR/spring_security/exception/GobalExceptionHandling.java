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
public class GobalExceptionHandling extends RuntimeException{
	@Autowired
	ResponseStructure rs;
	@ExceptionHandler(SQLIntegrityConstraintViolationException.class)
	public ResponseEntity<ResponseStructure<User>>sqlExceptionHandling(SQLIntegrityConstraintViolationException e){
		rs.setData(e.getMessage());
		rs.setStatus(HttpStatus.BAD_REQUEST.value());
		rs.setMessage("Data not match ");
		return new ResponseEntity<ResponseStructure<User>>(rs,HttpStatus.BAD_REQUEST);
	}
	
	

}
