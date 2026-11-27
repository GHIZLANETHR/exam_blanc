package org.ghizlane.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Around("execution(public * org.ghizlane.service..*(..))")
    public Object log(ProceedingJoinPoint joinPoint)
            throws Throwable {
        String method = joinPoint.getSignature().getName();
        long start = System.nanoTime();
        logger.info("Debut : {}", method);
        try {

            Object result = joinPoint.proceed();

            logger.info("Fin : {}", method);

            return result;

        } catch (Throwable exception) {

            logger.error(
                    "Erreur dans {} : {}",
                    method,
                    exception.getMessage()
            );

            throw exception;

        } finally {

            long duration = System.nanoTime() - start;

            logger.info(
                    "Duree : {} ns", duration);
        }
    }
}