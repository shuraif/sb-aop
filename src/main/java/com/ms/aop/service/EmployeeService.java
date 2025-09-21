package com.ms.aop.service;

import com.ms.aop.requests.EmployeeRequest;
import com.ms.aop.requests.JobRequest;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

  public String addEmployee(EmployeeRequest request) {
    return "Processed request for: " + request.getName();
  }

}
