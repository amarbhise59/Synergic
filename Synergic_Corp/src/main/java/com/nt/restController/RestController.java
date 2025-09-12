package com.nt.restController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.service.EmployeeService;

@Controller
public class RestController {
	
	@Autowired
	EmployeeService employeeService;
	
	public  String register() {
		return"register";
	}

}
