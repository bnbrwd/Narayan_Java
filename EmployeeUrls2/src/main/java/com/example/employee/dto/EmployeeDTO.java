package com.example.employee.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
	
	private Long id;
	private String name;
	private String email;
	private Integer age;
	private LocalDate dateOfJoining;
	private Boolean isActive; 
}
