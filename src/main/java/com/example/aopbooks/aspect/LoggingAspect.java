package com.example.aopbooks.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * LoggingAspect – tự động ghi log cho Controller và Service
 * <p>
 * Bước 1 : @Before    → áp dụng cho mọi method trong Controller
 *                        log tên method + danh sách tham số đầu vào.
 * Bước 2 : @AfterReturning → áp dụng cho mọi method trong Service
 *                        log tên method + kết quả trả về.
 * Bước 3 : @Around    → áp dụng cho mọi method trong Controller
 *                        đo thời gian thực thi (ms).
 * </p>
 */
@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // ── Pointcut definitions ─────────────────────────────────────────────────

    /** Tất cả method trong package controller */
    @Pointcut("within(com.example.aopbooks.controller..*)")
    public void controllerMethods() {}

    /** Tất cả method trong package service */
    @Pointcut("within(com.example.aopbooks.service..*)")
    public void serviceMethods() {}


    // ── Bước 1: @Before – log tên method + tham số đầu vào (Controller) ─────

    /**
     * Chạy TRƯỚC mỗi method của Controller.
     * Log ra: tên method đầy đủ và danh sách tham số.
     */
    @Before("controllerMethods()")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args     = joinPoint.getArgs();

        log.info("╔══════════════════════════════════════════════════════════");
        log.info("║ [BEFORE] Gọi method : {}", methodName);
        log.info("║ [BEFORE] Tham số    : {}", Arrays.toString(args));
        log.info("╚══════════════════════════════════════════════════════════");
    }


    // ── Bước 2: @AfterReturning – log tên method + kết quả (Service) ────────

    /**
     * Chạy SAU KHI method Service trả về giá trị bình thường (không exception).
     * Log ra: tên method và kết quả trả về.
     */
    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void logAfterReturningService(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().toShortString();

        log.info("┌──────────────────────────────────────────────────────────");
        log.info("│ [AFTER_RETURNING] Method hoàn thành : {}", methodName);
        log.info("│ [AFTER_RETURNING] Kết quả trả về    : {}", result);
        log.info("└──────────────────────────────────────────────────────────");
    }


    // ── Bước 3: @Around – đo thời gian thực thi (Controller) ────────────────

    /**
     * Bao quanh mỗi method Controller để đo thời gian thực thi (ms).
     * Log ra: tên method + thời gian thực hiện.
     */
    @Around("controllerMethods()")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().toShortString();
        long   startTime  = System.currentTimeMillis();

        log.info("▶ [AROUND] Bắt đầu thực thi : {}", methodName);

        Object result;
        try {
            result = joinPoint.proceed();           // thực thi method thực sự
        } catch (Throwable ex) {
            long elapsed = System.currentTimeMillis() - startTime;
            log.error("✖ [AROUND] Method {} ném ngoại lệ sau {} ms – {}", methodName, elapsed, ex.getMessage());
            throw ex;
        }

        long elapsed = System.currentTimeMillis() - startTime;
        log.info("◀ [AROUND] Kết thúc thực thi : {} | Thời gian: {} ms", methodName, elapsed);

        return result;
    }
}
