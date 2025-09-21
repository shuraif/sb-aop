package com.ms.aop.service;

import com.ms.aop.annotations.MethodLogger;
import com.ms.aop.requests.JobRequest;
import org.springframework.stereotype.Service;

@Service
public class JobService {

  @MethodLogger
  public String addJob(JobRequest request) {

    if(request.getSalary()<40000){
        throw new IllegalArgumentException("Salary must be at least 40000");
    }
    return "Processed request for: " + request.getDepartment();
  }
}
