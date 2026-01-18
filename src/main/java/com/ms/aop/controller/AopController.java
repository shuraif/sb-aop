package com.ms.aop.controller;

import com.ms.aop.requests.EmployeeRequest;
import com.ms.aop.requests.JobRequest;
import com.ms.aop.service.DepartmentService;
import com.ms.aop.service.EmployeeService;
import com.ms.aop.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AopController {

  @Autowired
  EmployeeService employeeService;

  @Autowired
  JobService jobService;

  @Autowired
  DepartmentService departmentService;

  @GetMapping("/aop")
  public String aop() {
    return "AOP";
  }

  @PostMapping("/add-employee")
  public String logRequest(@RequestBody EmployeeRequest request) {
    return employeeService.addEmployee(request);
  }

  @PostMapping("/add-job")
  public String logRequest2(@RequestBody JobRequest request) {
   // return jobService.addJob(request);
    return departmentService.addDepartment(request.getDepartment());
  }


}
