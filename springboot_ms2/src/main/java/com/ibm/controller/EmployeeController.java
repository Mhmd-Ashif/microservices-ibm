package com.ibm.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.model.Employee;
import com.ibm.services.EmployeeServiceImp;

import lombok.AllArgsConstructor;

import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/api/emp")
public class EmployeeController {
	private final EmployeeServiceImp employeeService;
	
	@GetMapping("/{id}")
	public Map<String, Object> getEmpById(@PathVariable Long id) {
		return employeeService.getEmp(id);
	}
	
	@PostMapping
	public String createEmp(@RequestBody Employee dept) {
		return employeeService.createEmp(dept);
	}

}
