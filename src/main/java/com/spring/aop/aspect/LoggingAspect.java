package com.spring.aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.stream.Collectors;

import org.aspectj.lang.reflect.MethodSignature;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Pointcut("execution(* com.spring.aop..*(..))")
    public void applicationPackagePointcut() {
    }

    @Before("applicationPackagePointcut()")
    public void logBefore(JoinPoint joinPoint) {
        logDetails(joinPoint, true);
    }

    @After("applicationPackagePointcut()")
    public void logAfter(JoinPoint joinPoint) {
        logDetails(joinPoint, false);
    }

    private void logDetails(JoinPoint joinPoint, boolean isBefore) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getName();
        String className = signature.getDeclaringType().getSimpleName();
        
        String[] paramNames = signature.getParameterNames();
        Object[] args = joinPoint.getArgs();
        
        StringBuilder argsLog = new StringBuilder();
        if (paramNames != null && args != null) {
            for (int i = 0; i < args.length; i++) {
                if (i > 0) argsLog.append(", ");
                argsLog.append(paramNames[i]).append(" - ").append(args[i]);
            }
        } else {
             argsLog.append(Arrays.stream(args).map(Object::toString).collect(Collectors.joining(", ")));
        }

        String delimiter = "=================================================";
        String action = isBefore ? "Entering" : "Exiting";
        
        log.info("\n{}\n{} {} of {}\nArguments: {}\n{}", delimiter, action, methodName, className, argsLog, delimiter);
    }
}
