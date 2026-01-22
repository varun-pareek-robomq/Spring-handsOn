package org.aopdemo.AOPDemo.aspect;

import org.aopdemo.AOPDemo.LogExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExecutionTimeAspect {
    @Around("@annotation(logExecutionTime)")
    public Object logExecutionTime(
            ProceedingJoinPoint joinPoint,
            LogExecutionTime logExecutionTime
    ) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object res = joinPoint.proceed();
        long executionTime = System.currentTimeMillis() - startTime;
        System.out.println(joinPoint.getSignature().getName() +"() executed in "+executionTime+" ms");
        return res;
    }
}
