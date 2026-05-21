package org.example.session07_b3.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.session07_b3.Exception.InvalidOtpException;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {
    @Around("@annotation(org.example.session07_b3.aspect.RequiresOTP)")
    public Object verifyOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String otp = null;
        for (Object arg : args) {
            if (arg instanceof String) {
                otp = (String) arg;
            }
        }
        if(otp == null|| otp.trim().isEmpty()){
            throw new InvalidOtpException("OTP ko đc để trống");
        }
        if(!otp.equals("1234")){
            throw new InvalidOtpException("OTP ko hợp lệ");
        }
        return joinPoint.proceed(args);
    }
}
