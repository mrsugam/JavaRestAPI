package com.springproject.jobportal.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    // return type, class-name.method-name(args)

    @Before("execution(* com.springproject.jobportal.service.JobService.getJob(..)) || execution(* com.springproject.jobportal.service.JobService.getAllJobs(..))")
    public void legMethodCall(JoinPoint jp){
        LOGGER.info("Method called " + jp.getSignature().getName());

    }

    @After("execution(* com.springproject.jobportal.service.JobService.getJob(..)) || execution(* com.springproject.jobportal.service.JobService.getAllJobs(..))")
    public void legMethodExecuted(JoinPoint jp){
        LOGGER.info("Method executed " + jp.getSignature().getName());

    }

    @AfterThrowing("execution(* com.springproject.jobportal.service.JobService.getJob(..)) || execution(* com.springproject.jobportal.service.JobService.getAllJobs(..))")
    public void legMethodCrased(JoinPoint jp){
        LOGGER.info("Method has some issue " + jp.getSignature().getName());

    }

    @AfterReturning("execution(* com.springproject.jobportal.service.JobService.getJob(..)) || execution(* com.springproject.jobportal.service.JobService.getAllJobs(..))")
    public void legMethodExecutedSuccess(JoinPoint jp){
        LOGGER.info("Method Executed Successfully " + jp.getSignature().getName());

    }
}
