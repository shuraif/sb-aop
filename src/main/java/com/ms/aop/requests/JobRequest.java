package com.ms.aop.requests;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobRequest {

  private String department;
  private Integer salary;

  @Override
  public String toString() {
    return "Department :" + this.getDepartment() + " , Salary : " + this.getSalary();
  }

}
