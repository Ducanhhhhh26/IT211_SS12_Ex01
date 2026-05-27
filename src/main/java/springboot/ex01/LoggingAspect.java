package springboot.ex01;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Step 1: @Before for all controller methods: log method name + input params
    @Before("execution(* springboot.ex01.*Controller.*(..))")
    public void beforeController(JoinPoint joinPoint) {
        String method = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();
        StringBuilder sb = new StringBuilder();
        sb.append("[Before] ").append(method).append(" called with args=");
        if (args == null || args.length == 0) {
            sb.append("[]");
        } else {
            sb.append('[');
            for (int i = 0; i < args.length; i++) {
                sb.append(args[i]);
                if (i < args.length - 1) sb.append(',');
            }
            sb.append(']');
        }
        logger.info(sb.toString());
    }

    // Step 2: @AfterReturning for all service methods: log method name + return value
    @AfterReturning(pointcut = "execution(* springboot.ex01.*Service.*(..))", returning = "result")
    public void afterService(JoinPoint joinPoint, Object result) {
        String method = joinPoint.getSignature().toShortString();
        logger.info("[AfterReturning] {} returned -> {}", method, result);
    }

    // Step 3: @Around for controller methods: measure execution time
    @Around("execution(* springboot.ex01.*Controller.*(..))")
    public Object aroundController(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            Object ret = pjp.proceed();
            return ret;
        } finally {
            long end = System.currentTimeMillis();
            String method = pjp.getSignature().toShortString();
            logger.info("[Around] {} executed in {} ms", method, (end - start));
        }
    }
}

