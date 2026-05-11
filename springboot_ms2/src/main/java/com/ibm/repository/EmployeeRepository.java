package com.ibm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ibm.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
