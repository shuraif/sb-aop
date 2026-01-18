package com.ms.aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

  @Before("execution(* com.ms.aop.service.DemoService.*(..))")
  public void logBeforeService(JoinPoint joinPoint) {
    Object[] args = joinPoint.getArgs();
    System.out.println("DemoService method"+ joinPoint.getSignature().getName() +" called with parameters:");
    for (Object arg : args) {
      System.out.println(arg.toString());
    }
  }

  @AfterReturning(
      pointcut = "execution(* com.ms.aop.service.*.*(..))",
      returning = "result"
  )
  public void logAfterReturning(JoinPoint joinPoint, Object result) {
    System.out.println("Method " + joinPoint.getSignature().getName() + " returned: " + result);
  }

  @After("execution(* com.ms.aop.service.*.*(..))")
  public void logAfter(JoinPoint joinPoint) {
    System.out.println("Method " + joinPoint.getSignature().getName() + " has completed execution.");
  }

  @Around("execution(* com.ms.aop.service.*.*(..))")
  public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
    System.out.println("Around advice: Before method " + joinPoint.getSignature().getName());
    Object result = joinPoint.proceed();
    System.out.println("Around advice: After method " + joinPoint.getSignature().getName());
    return result;
  }

  @AfterThrowing("execution(* com.ms.aop.service.*.*(..))")
  public void logAfterThrowing(JoinPoint joinPoint) {
    System.out.println("Exception thrown in method: " + joinPoint.getSignature().getName());
  }

  @After("@annotation(com.ms.aop.annotations.MethodLogger)")
  public void logAfterWithin(JoinPoint joinPoint) {
    System.out.println("After within advice: Method ");
  }


  @Before("within(com.ms.aop.service.*)")
  public void logBeforeWithin(JoinPoint joinPoint) {
    System.out.println("Before within advice: Method " + joinPoint.getSignature().getName());
  }

}
