package com.session07ex02.aspect;

import com.session07ex02.exception.AccessDeniedException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP"; // Giả lập user hiện tại chỉ là VIP

    @Before("execution(* com.session07ex02.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();

        if (!"ADMIN".equals(currentUserRole)) {
            throw new AccessDeniedException(
                    "TRUY CẬP BỊ TỪ CHỐI! User không có quyền gọi phương thức: " + methodName
            );
        }

        System.out.println("SECURITY: User có quyền ADMIN, cho phép thực thi " + methodName);
    }
}
