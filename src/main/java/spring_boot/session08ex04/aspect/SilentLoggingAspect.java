package spring_boot.session08ex04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SilentLoggingAspect {
    @AfterThrowing(pointcut = "execution(* spring_boot.session08ex04.service.impl.*.*(..))", throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) {
        String className = joinPoint.getTarget()
                        .getClass()
                        .getSimpleName();

        String methodName = joinPoint.getSignature().getName();
        System.out.println("[Lịch sử] "
                        + className
                        + " - "
                        + methodName
                        + " - "
                        + ex.getMessage()
        );
    }
}
