package org.ghizlane.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.ghizlane.annotations.SecuredBy;
import org.ghizlane.security.SecurityContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Order(2)
public class SecurityAspect {
    @Around(value = "@annotation(securedBy)", argNames = "joinPoint,securedBy"
    )
    public Object secure(ProceedingJoinPoint joinPoint, SecuredBy securedBy) throws Throwable {
        String currentRole = SecurityContext.getRole();
        boolean authorized = currentRole != null
                        && Arrays.asList(securedBy.roles())
                        .contains(currentRole);
        if (!authorized) {
            throw new SecurityException("Acces refuse pour le role : "
                            + currentRole);
        }
        System.out.println(
                "Acces autorise : " + currentRole);

        return joinPoint.proceed();
    }
}