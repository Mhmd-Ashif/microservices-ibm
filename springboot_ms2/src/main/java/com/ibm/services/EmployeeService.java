package com.ibm.services;

import com.ibm.model.Employee;

import java.util.Map;

public interface EmployeeService {
	public Map<String,Object> getEmp(Long id);
}
