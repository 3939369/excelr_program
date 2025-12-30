package com.excelR.spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
	@GetMapping("/m1")
//	http://localhost:8080/m1
	public String m1() {
		return "m1 method from spring security";
	}

}
