package com.ibm.services;

import ch.qos.logback.core.net.SyslogOutputStream;
import org.springframework.stereotype.Service;

import com.ibm.model.Employee;
import com.ibm.repository.EmployeeRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Service
@AllArgsConstructor
public class EmployeeServiceImp implements EmployeeService {
	private final EmployeeRepository employeeRepo;
//	private final RestTemplate restTemplate;
//	private final WebClient webClient;
	private final EmployeeClient employeeClient;
//	@Override
//	public Map<String, Object> getEmp(Long id) {
//		Employee emp = employeeRepo.findById(id).orElseThrow(()->new EntityNotFoundException("User not found"));
////		System.out.println(emp);
//		String deptUrl = "http://localhost:8080/api/dept/getdept/"+emp.getDepartmentName();
//		Map<String, Object> dept = webClient.get().uri(deptUrl).retrieve().bodyToMono(Map.class).block();
////		System.out.println(dept);
//		Map<String, Object> response = new HashMap<>();
//		response.put("employee", emp);
//		response.put("department", dept);
//
//		return response;
//
//	}

@Override
public Map<String, Object> getEmp(Long id) {

	Employee emp = employeeRepo.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("User not found"));

	Map<String, Object> dept =
			employeeClient.getDepartment(emp.getDepartmentName());

	Map<String, Object> response = new HashMap<>();
	response.put("employee", emp);
	response.put("department", dept);

	return response;
}

	public String createEmp(Employee dept) {
		// TODO Auto-generated method stub
		Employee data = employeeRepo.save(dept);
		if(data != null) {
			return "Data Inserted Successfully ✅";
		}
		return "Data is not inserted ❌";
	}

}
