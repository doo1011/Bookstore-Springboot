package org.kdhur.bookstore.common;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
public class ResultWrapperAspect {

    @Pointcut("execution(* org.kdhur.bookstore..*Controller.*(..))")
    public void controllerMethods() {}

    @Around("controllerMethods()")
    public Object wrapResult(ProceedingJoinPoint joinPoint) throws Throwable {
        Object returnValue = joinPoint.proceed();

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        // 상태코드 읽기
        HttpStatus status = HttpStatus.OK;
        if (method.isAnnotationPresent(SuccessStatus.class)) {
            status = method.getAnnotation(SuccessStatus.class).value();
        }

        // void 반환 시
        if (returnValue == null) {
            return ResponseEntity.status(status).body(Result.success());
        }

        // 이미 Result 타입이면 그대로 반환
        if (returnValue instanceof Result) {
            return ResponseEntity.status(status).body(returnValue);
        }

        // 일반 DTO라면 감싸서 반환
        return ResponseEntity.status(status).body(Result.success(returnValue));
    }
}
