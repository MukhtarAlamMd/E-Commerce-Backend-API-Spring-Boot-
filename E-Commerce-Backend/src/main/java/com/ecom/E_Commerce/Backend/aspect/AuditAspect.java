package com.ecom.E_Commerce.Backend.aspect;

import com.ecom.E_Commerce.Backend.service.AuditLogService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AuditAspect {

    private final AuditLogService auditService;

    public AuditAspect(AuditLogService auditService) {
        this.auditService = auditService;
    }

    @AfterReturning("execution(* com.ecom.E_Commerce.Backend.service.impl.*.update*(..))")
    public void logUpdateOperation(JoinPoint jp) {
        auditService.log(1L, "UPDATE", jp.getSignature().toShortString());
    }
}
