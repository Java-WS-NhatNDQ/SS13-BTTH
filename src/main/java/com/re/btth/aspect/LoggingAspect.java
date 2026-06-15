package com.re.btth.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Pointcut("execution(* com.re.btth.controller.*.*(..))")
    public void controllerMethods() {}

    @Pointcut("execution(* com.re.btth.service.*.*(..))")
    public void serviceMethods() {}

    @Before("controllerMethods()")
    public void logMethodName(JoinPoint joinPoint) {
        log.info("Method called: {}", joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void logServiceResult(JoinPoint joinPoint, Object result) {
        if (result != null) {
            log.info("Method {} returned: {}", joinPoint.getSignature().getName(), result.toString());
        } else {
            log.info("Method {} returned: null", joinPoint.getSignature().getName());
        }
    }

    @Around("controllerMethods()")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long elapsed = System.currentTimeMillis() - start;
        log.info("Method {} executed in {} ms", joinPoint.getSignature().getName(), elapsed);
        return result;
    }
}
