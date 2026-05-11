package com.ibm.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "springboot-ms1")

public interface EmployeeClient {
    @GetMapping("/api/dept/getdept/{deptName}")
    Map<String, Object> getDepartment(@PathVariable("deptName") String deptName);
}