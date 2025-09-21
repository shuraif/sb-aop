package com.ms.aop.aspect;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ControllerAspect {

  @Autowired
  private HttpServletRequest request;

  @Before("execution(* com.ms.aop.controller.AopController.*(..))")
  public void logBefore() {
    System.out.println("LoggingAspect.logBefore()");
    System.out.println("Request URI: " + request.getRequestURI());
    System.out.println("HTTP Method: " + request.getMethod());
  }


}
