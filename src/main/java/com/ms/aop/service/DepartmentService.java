package com.ms.aop.service;

import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

  public String addDepartment(String departmentName) {
    return "Processed request for: " + departmentName;
  }
}
