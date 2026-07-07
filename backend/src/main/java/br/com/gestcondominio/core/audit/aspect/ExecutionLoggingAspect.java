package br.com.gestcondominio.core.audit.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class ExecutionLoggingAspect {

    private static final Logger LOG = LoggerFactory.getLogger(ExecutionLoggingAspect.class);

    @Pointcut("execution(public * br.com.gestcondominio.condominium.services..*(..))")
    public void condominiumServices() {}

    @Pointcut("execution(public * br.com.gestcondominio.finance.services..*(..))")
    public void financeServices() {}

    @Pointcut("execution(public * br.com.gestcondominio.billing.services..*(..))")
    public void billingServices() {}

    @Pointcut("execution(public * br.com.gestcondominio.people.services..*(..))")
    public void peopleServices() {}

    @Pointcut("execution(public * br.com.gestcondominio.operations..services..*(..))")
    public void operationsServices() {}

    @Pointcut("condominiumServices() || financeServices() || billingServices() || peopleServices() || operationsServices()")
    public void businessServices() {}

    @Around("businessServices()")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String username = extractUsername();
        String method = joinPoint.getSignature().toShortString();
        String args = Arrays.toString(joinPoint.getArgs());

        LOG.info("User={} | Method={} | Args={}", username, method, args);

        try {
            Object result = joinPoint.proceed();
            long elapsed = System.currentTimeMillis() - start;
            LOG.info("User={} | Method={} | Completed in {}ms", username, method, elapsed);
            return result;
        } catch (Throwable ex) {
            long elapsed = System.currentTimeMillis() - start;
            LOG.error("User={} | Method={} | Failed after {}ms | Error={}", username, method, elapsed, ex.getMessage());
            throw ex;
        }
    }

    @AfterThrowing(pointcut = "businessServices()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        String username = extractUsername();
        String method = joinPoint.getSignature().toShortString();
        String args = Arrays.toString(joinPoint.getArgs());
        LOG.error("User={} | Method={} | Args={} | Exception={}", username, method, args, ex.getMessage());
    }

    private String extractUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName())) {
            return auth.getName();
        }
        return "anonymous";
    }
}
