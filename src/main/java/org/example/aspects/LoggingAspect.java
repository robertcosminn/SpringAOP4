package org.example.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.model.Comment;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class LoggingAspect {

    private Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    @Around("execution(* org.example.services.*.*(..))")
    public Object aspectLog(ProceedingJoinPoint joinPoint) throws Throwable{

        String methodName = joinPoint.getSignature().getName();
        Object [] arguments = joinPoint.getArgs();

        logger.info("Method is: " + methodName + " including: " + arguments);

        Comment comment = new Comment();
        comment.setText("Cucurigu");
        comment.setAuthor("Mircea Badea");

        Object[] newArgs = {comment};

        Object result = joinPoint.proceed(newArgs);

        logger.info("Method executed and returned " + result);

        return "FAILED";
    }

}
