package com.example.employee.controllers;

import java.time.LocalDate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.dto.EmployeeDTO;

@RestController
@RequestMapping(path = "employees")
public class EmployeeController {
	
	@GetMapping(path = "/{employeeId}")
	public EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") Long id) {
		return new EmployeeDTO(id,"Pankaj","pankaj@gmail.com",26,LocalDate.of(2027, 10, 27),true);
	}
	
	

}
