package com.excelR.spring_security.dto;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import lombok.Data;
@Data
@Component
public class ResponseStructure <T>{
	T data;
	int status;
	String message;
	private LocalDateTime dataTime=LocalDateTime.now();
	

}
